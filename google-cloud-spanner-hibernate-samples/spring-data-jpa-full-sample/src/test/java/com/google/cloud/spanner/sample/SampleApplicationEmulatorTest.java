/*
 * Copyright 2019-2024 Google LLC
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

package com.google.cloud.spanner.sample;

import static org.junit.Assert.assertTrue;

import com.google.cloud.spanner.SpannerOptionsHelper;
import com.google.cloud.spanner.connection.SpannerPool;
import io.opentelemetry.api.GlobalOpenTelemetry;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.utility.DockerImageName;

/** Runs the sample application on the emulator. */
@RunWith(JUnit4.class)
public class SampleApplicationEmulatorTest {
  private static GenericContainer<?> emulator;

  /** Starts the emulator in a test container. */
  @BeforeClass
  public static void setup() {
    emulator =
        new GenericContainer<>(
                DockerImageName.parse("gcr.io/cloud-spanner-emulator/emulator:latest"))
            .withExposedPorts(9010)
            .waitingFor(Wait.forLogMessage(".*gRPC server listening.*", 1));
    emulator.start();
  }

  /** Stops the emulator. */
  @AfterClass
  public static void cleanup() {
    SpannerPool.closeSpannerPool();
    if (emulator != null) {
      emulator.stop();
    }
  }

  @Test
  public void testRunApplication() {
    SpannerOptionsHelper.resetActiveTracingFramework();
    GlobalOpenTelemetry.resetForTest();

    System.setProperty("spanner.emulator", "true");
    System.setProperty("spanner.host", "//localhost:" + emulator.getMappedPort(9010));

    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    PrintStream printStream = new PrintStream(outputStream);
    PrintStream originalSystemOut = System.out;
    System.setOut(printStream);

    SampleApplication.main(new String[] {});

    System.out.flush();
    System.setOut(originalSystemOut);

    String output = outputStream.toString();
    assertTrue(output, output.contains("Found 10 active singers"));
  }
}
