/*
 * Copyright 2019-2020 Google LLC
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA 02110-1301, USA
 */

package com.google.cloud.spanner.hibernate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.google.cloud.spanner.hibernate.schema.SpannerSchemaManagementTool;
import com.mockrunner.base.NestedApplicationException;
import com.mockrunner.mock.jdbc.MockConnection;
import com.mockrunner.mock.jdbc.MockDriver;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.sql.DataSource;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.dialect.H2Dialect;
import org.hibernate.tool.schema.TargetType;
import org.hibernate.tool.schema.internal.HibernateSchemaManagementTool;
import org.hibernate.tool.schema.internal.exec.JdbcContext;
import org.hibernate.tool.schema.spi.GenerationTarget;
import org.hibernate.tool.schema.spi.SchemaManagementTool;
import org.hibernate.tool.schema.spi.ScriptTargetOutput;
import org.hibernate.tool.schema.spi.TargetDescriptor;
import org.junit.Test;

/**
 * Tests the {@link SpannerServiceContributor}.
 *
 * @author Mike Eltsufin
 */
public class SpannerServiceContributorTest {

  @Test
  public void testUserAgentContribution() throws SQLException {
    AtomicBoolean obtainedConnection = new AtomicBoolean();
    // create mock Driver so we can intercept the call to Driver.connect(url, props)
    MockDriver mockDriver =
        new MockDriver() {
          public Connection connect(String url, Properties info) throws SQLException {
            if (info.get("userAgent").equals("sp-hib")) {
              obtainedConnection.set(true);
              return super.connect(url, info);
            }
            throw new SQLException(
                String.format(
                    "Missing or unexpected user agent string: %s", info.get("userAgent")));
          }
        };
    // Mock Connection + DatabaseMetaData
    Connection mockConnection = mock(Connection.class);
    DatabaseMetaData mockMetaData = mock(DatabaseMetaData.class);
    Statement mockStatement = mock(Statement.class);
    when(mockConnection.getMetaData()).thenReturn(mockMetaData);
    when(mockMetaData.getDriverName()).thenReturn("MockDriver");
    when(mockMetaData.getDatabaseProductName()).thenReturn("Spanner");
    when(mockMetaData.getDatabaseProductVersion()).thenReturn("0.0");
    when(mockMetaData.getDriverVersion()).thenReturn("0.0");
    when(mockConnection.createStatement()).thenReturn(mockStatement);
    when(mockStatement.getFetchSize()).thenReturn(0);
    mockDriver.setupConnection(mockConnection);

    // make sure our mock driver is discovered by Hibernate
    deregisterDrivers();
    DriverManager.registerDriver(mockDriver);

    StandardServiceRegistry registry =
        new StandardServiceRegistryBuilder()
            .applySetting("hibernate.dialect", SpannerDialect.class.getName())
            // must NOT set a driver class name so that Hibernate will use java.sql.DriverManager
            // and discover the only mock driver we have set up.
            .applySetting("hibernate.connection.url", "unused")
            .applySetting("hibernate.connection.username", "unused")
            .applySetting("hibernate.connection.password", "unused")
            .build();

    // trigger creation of connections for the connection pool
    Metadata metadata = new MetadataSources(registry).buildMetadata();

    // verify that our mock Driver.connect(url, props) was called and returned a connection.
    assertThat(obtainedConnection.get()).isTrue();
  }

  @Test
  public void testDistinctSchemaManagementToolPerServiceRegistry() throws SQLException {
    MockConnection connectionA = createReusableMockConnection();
    MockConnection connectionB = createReusableMockConnection();

    StandardServiceRegistry registryA = buildRegistry(SpannerDialect.class, connectionA, "none");
    StandardServiceRegistry registryB = buildRegistry(SpannerDialect.class, connectionB, "none");
    try {
      SchemaManagementTool toolA = registryA.getService(SchemaManagementTool.class);
      SchemaManagementTool toolB = registryB.getService(SchemaManagementTool.class);

      assertThat(toolA).isInstanceOf(SpannerSchemaManagementTool.class);
      assertThat(toolB).isInstanceOf(SpannerSchemaManagementTool.class);
      assertThat(toolA).isNotSameAs(toolB);
      // Each registry still caches its own SchemaManagementTool instance.
      assertThat(registryA.getService(SchemaManagementTool.class)).isSameAs(toolA);

      SpannerSchemaManagementTool spannerToolA = (SpannerSchemaManagementTool) toolA;
      SpannerSchemaManagementTool spannerToolB = (SpannerSchemaManagementTool) toolB;

      // Initializing registryB must not overwrite registryA's injected ServiceRegistry.
      assertThat(spannerToolA.getServiceRegistry()).isSameAs(registryA);
      assertThat(spannerToolB.getServiceRegistry()).isSameAs(registryB);

      JdbcContext jdbcContextA = spannerToolA.resolveJdbcContext(Collections.emptyMap());
      JdbcContext jdbcContextB = spannerToolB.resolveJdbcContext(Collections.emptyMap());
      assertThat(jdbcContextA.getJdbcConnectionAccess().obtainConnection()).isSameAs(connectionA);
      assertThat(jdbcContextB.getJdbcConnectionAccess().obtainConnection()).isSameAs(connectionB);

      // Destroying registryB must not break registryA's SchemaManagementTool.
      StandardServiceRegistryBuilder.destroy(registryB);
      registryB = null;

      assertThat(spannerToolA.getServiceRegistry()).isSameAs(registryA);
      JdbcContext jdbcContextAAfterDestroy =
          spannerToolA.resolveJdbcContext(Collections.emptyMap());
      assertThat(jdbcContextAAfterDestroy.getJdbcConnectionAccess().obtainConnection())
          .isSameAs(connectionA);
    } finally {
      if (registryB != null) {
        StandardServiceRegistryBuilder.destroy(registryB);
      }
      StandardServiceRegistryBuilder.destroy(registryA);
    }
  }

  @Test
  public void testSchemaOperationsTargetOwnDatabaseAcrossSessionFactories() throws SQLException {
    MockConnection connectionA = createReusableMockConnection();
    connectionA.setMetaData(
        MockJdbcUtils.metaDataBuilder()
            .setTables(Collections.singletonMap("EntityA", Collections.singletonList("id")))
            .build());

    MockConnection connectionB = createReusableMockConnection();
    connectionB.setMetaData(
        MockJdbcUtils.metaDataBuilder()
            .setTables(Collections.singletonMap("EntityB", Collections.singletonList("id")))
            .build());

    StandardServiceRegistry registryA = buildRegistry(SpannerDialect.class, connectionA, "create");
    StandardServiceRegistry registryB = buildRegistry(SpannerDialect.class, connectionB, "create");
    SessionFactory factoryA = null;
    SessionFactory factoryB = null;
    try {
      factoryA =
          new MetadataSources(registryA)
              .addAnnotatedClass(EntityA.class)
              .buildMetadata()
              .buildSessionFactory();
      // Bootstrapping factoryB initializes registryB's SchemaManagementTool after factoryA.
      factoryB =
          new MetadataSources(registryB)
              .addAnnotatedClass(EntityB.class)
              .buildMetadata()
              .buildSessionFactory();

      int statementsOnABeforeDrop =
          connectionA.getStatementResultSetHandler().getExecutedStatements().size();
      int statementsOnBBeforeDrop =
          connectionB.getStatementResultSetHandler().getExecutedStatements().size();

      // Schema validation for factoryA must inspect DB A (which has EntityA), not DB B.
      factoryA.getSchemaManager().validateMappedObjects();

      // Dropping and exporting factoryA's schema must execute against DB A, never DB B.
      factoryA.getSchemaManager().dropMappedObjects(false);
      List<String> allStatementsOnA =
          connectionA.getStatementResultSetHandler().getExecutedStatements();
      List<String> allStatementsOnB =
          connectionB.getStatementResultSetHandler().getExecutedStatements();

      assertThat(allStatementsOnA.subList(statementsOnABeforeDrop, allStatementsOnA.size()))
          .containsExactly("START BATCH DDL", "drop table if exists EntityA", "RUN BATCH");
      assertThat(allStatementsOnB.subList(statementsOnBBeforeDrop, allStatementsOnB.size()))
          .isEmpty();

      // Closing factoryB must not prevent factoryA from running schema operations against DB A.
      factoryB.close();
      factoryB = null;

      int statementsOnABeforeExport =
          connectionA.getStatementResultSetHandler().getExecutedStatements().size();
      connectionA.setMetaData(MockJdbcUtils.metaDataBuilder().build());
      factoryA.getSchemaManager().exportMappedObjects(false);

      List<String> statementsAfterExportOnA =
          connectionA.getStatementResultSetHandler().getExecutedStatements();
      assertThat(
              statementsAfterExportOnA.subList(
                  statementsOnABeforeExport, statementsAfterExportOnA.size()))
          .containsExactly(
              "START BATCH DDL",
              "create table EntityA (id string(255) not null) PRIMARY KEY (id)",
              "RUN BATCH");
    } finally {
      if (factoryB != null) {
        factoryB.close();
      } else {
        StandardServiceRegistryBuilder.destroy(registryB);
      }
      if (factoryA != null) {
        factoryA.close();
      } else {
        StandardServiceRegistryBuilder.destroy(registryA);
      }
    }
  }

  @Test
  public void testDistinctSchemaManagementToolForSpannerDialectSubclass() throws SQLException {
    MockConnection connectionA = createReusableMockConnection();
    MockConnection connectionB = createReusableMockConnection();

    StandardServiceRegistry registryA =
        buildRegistry(CustomSpannerDialect.class, connectionA, "none");
    StandardServiceRegistry registryB =
        buildRegistry(CustomSpannerDialect.class, connectionB, "none");
    try {
      SchemaManagementTool toolA = registryA.getService(SchemaManagementTool.class);
      SchemaManagementTool toolB = registryB.getService(SchemaManagementTool.class);

      assertThat(toolA).isInstanceOf(SpannerSchemaManagementTool.class);
      assertThat(toolB).isInstanceOf(SpannerSchemaManagementTool.class);
      assertThat(toolA).isNotSameAs(toolB);
      assertThat(((SpannerSchemaManagementTool) toolA).getServiceRegistry()).isSameAs(registryA);
      assertThat(((SpannerSchemaManagementTool) toolB).getServiceRegistry()).isSameAs(registryB);
    } finally {
      StandardServiceRegistryBuilder.destroy(registryB);
      StandardServiceRegistryBuilder.destroy(registryA);
    }
  }

  @Test
  public void testCustomGenerationTargetNotSharedAcrossRegistries() throws SQLException {
    MockConnection connectionA = createReusableMockConnection();
    MockConnection connectionB = createReusableMockConnection();

    StandardServiceRegistry registryA = buildRegistry(SpannerDialect.class, connectionA, "none");
    StandardServiceRegistry registryB = buildRegistry(SpannerDialect.class, connectionB, "none");
    try {
      SpannerSchemaManagementTool toolA =
          (SpannerSchemaManagementTool) registryA.getService(SchemaManagementTool.class);
      SpannerSchemaManagementTool toolB =
          (SpannerSchemaManagementTool) registryB.getService(SchemaManagementTool.class);

      GenerationTarget customTargetB = mock(GenerationTarget.class);
      toolB.setCustomDatabaseGenerationTarget(customTargetB);

      TargetDescriptor databaseTargetDescriptor =
          new TargetDescriptor() {
            @Override
            public EnumSet<TargetType> getTargetTypes() {
              return EnumSet.of(TargetType.DATABASE);
            }

            @Override
            public ScriptTargetOutput getScriptTargetOutput() {
              return null;
            }
          };

      JdbcContext jdbcContextB = toolB.resolveJdbcContext(Collections.emptyMap());
      GenerationTarget[] targetsB =
          toolB.buildGenerationTargets(
              databaseTargetDescriptor, jdbcContextB, Collections.emptyMap(), true);
      assertThat(targetsB).containsExactly(customTargetB);

      JdbcContext jdbcContextA = toolA.resolveJdbcContext(Collections.emptyMap());
      GenerationTarget[] targetsA =
          toolA.buildGenerationTargets(
              databaseTargetDescriptor, jdbcContextA, Collections.emptyMap(), true);
      assertThat(targetsA).hasSize(1);
      assertThat(targetsA[0]).isNotSameAs(customTargetB);
    } finally {
      StandardServiceRegistryBuilder.destroy(registryB);
      StandardServiceRegistryBuilder.destroy(registryA);
    }
  }

  @Test
  public void testNonSpannerDialectUsesDefaultSchemaManagementTool() throws SQLException {
    MockConnection connection = createReusableMockConnection();
    StandardServiceRegistry registry = buildRegistry(H2Dialect.class, connection, "none");
    try {
      SchemaManagementTool tool = registry.getService(SchemaManagementTool.class);
      assertThat(tool).isInstanceOf(HibernateSchemaManagementTool.class);
      assertThat(tool).isNotInstanceOf(SpannerSchemaManagementTool.class);
    } finally {
      StandardServiceRegistryBuilder.destroy(registry);
    }
  }

  private static MockConnection createReusableMockConnection() throws SQLException {
    MockConnection connection =
        new MockConnection() {
          @Override
          public void close() {
            // Keep the mock connection open across multiple connection-provider checkouts.
          }
        };
    connection.setMetaData(MockJdbcUtils.metaDataBuilder().build());
    return connection;
  }

  private static StandardServiceRegistry buildRegistry(
      Class<?> dialectClass, Connection connection, String hbm2ddlAuto) throws SQLException {
    DataSource dataSource = mock(DataSource.class);
    when(dataSource.getConnection()).thenReturn(connection);
    return new StandardServiceRegistryBuilder()
        .applySetting(AvailableSettings.DIALECT, dialectClass.getName())
        .applySetting(AvailableSettings.DATASOURCE, dataSource)
        .applySetting(AvailableSettings.HBM2DDL_AUTO, hbm2ddlAuto)
        .build();
  }

  private void deregisterDrivers() {
    try {
      Enumeration<Driver> drivers = DriverManager.getDrivers();
      while (drivers.hasMoreElements()) {
        DriverManager.deregisterDriver(drivers.nextElement());
      }
    } catch (SQLException exc) {
      throw new NestedApplicationException(exc);
    }
  }

  /** Subclass of {@link SpannerDialect} to verify subclass detection in service initiation. */
  public static class CustomSpannerDialect extends SpannerDialect {}

  @Entity(name = "EntityA")
  static class EntityA {
    @Id private String id;
  }

  @Entity(name = "EntityB")
  static class EntityB {
    @Id private String id;
  }
}
