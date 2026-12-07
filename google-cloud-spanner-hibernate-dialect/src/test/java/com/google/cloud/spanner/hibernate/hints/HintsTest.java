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

package com.google.cloud.spanner.hibernate.hints;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.google.cloud.spanner.hibernate.hints.Hints.HashJoinBuildSide;
import com.google.cloud.spanner.hibernate.hints.Hints.HashJoinExecution;
import com.google.cloud.spanner.hibernate.hints.Hints.IndexStrategy;
import com.google.cloud.spanner.hibernate.hints.Hints.JoinMethod;
import com.google.cloud.spanner.hibernate.hints.Hints.LockScannedRanges;
import com.google.cloud.spanner.hibernate.hints.Hints.ScanMethod;
import com.google.cloud.spanner.hibernate.hints.ReplaceQueryPartsHint.ReplaceMode;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.function.Function;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

/** Tests for the {@link Hints} util class. */
@RunWith(JUnit4.class)
public class HintsTest {

  @Test
  public void testForceIndexFrom() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" from \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" from singers @{FORCE_INDEX=idx_singers_active} \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.forceIndexFrom("singers", "idx_singers_active", ReplaceMode.ALL).toComment());
  }

  @Test
  public void testForceIndexJoin() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" join \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" join singers @{FORCE_INDEX=idx_singers_active} \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.forceIndexJoin("singers", "idx_singers_active", ReplaceMode.ALL).toComment());
  }

  @Test
  public void testGroupByScanOptimizationFrom() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" from \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" from singers @{GROUPBY_SCAN_OPTIMIZATION=true} \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.groupByScanOptimizationFrom("singers", true, ReplaceMode.ALL).toComment());
  }

  @Test
  public void testGroupByScanOptimizationJoin() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" join \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" join singers @{GROUPBY_SCAN_OPTIMIZATION=false} \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.groupByScanOptimizationJoin("singers", false, ReplaceMode.ALL).toComment());
  }

  @Test
  public void testScanMethodFrom() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" from \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" from singers @{SCAN_METHOD=BATCH} \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.scanMethodFrom("singers", ScanMethod.BATCH, ReplaceMode.ALL).toComment());
  }

  @Test
  public void testScanMethodJoin() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" join \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" join singers @{SCAN_METHOD=ROW} \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.scanMethodJoin("singers", ScanMethod.ROW, ReplaceMode.ALL).toComment());
  }

  @Test
  public void testIndexStrategyFrom() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" from \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" from singers @{INDEX_STRATEGY=FORCE_INDEX_UNION} \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.indexStrategyFrom("singers", IndexStrategy.FORCE_INDEX_UNION, ReplaceMode.ALL)
            .toComment());
  }

  @Test
  public void testIndexStrategyJoin() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" join \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" join singers @{INDEX_STRATEGY=FORCE_INDEX_UNION} \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.indexStrategyJoin("singers", IndexStrategy.FORCE_INDEX_UNION, ReplaceMode.ALL)
            .toComment());
  }

  @Test
  public void testForceJoinOrder() {
    assertEquals(
        "{\n"
            + "  \"spanner_replacements\": [\n"
            + "    {\n"
            + "      \"regex\": \" join \\\\Qsingers\\\\E \",\n"
            + "      \"replacement\": \" join@{FORCE_JOIN_ORDER=true} singers \",\n"
            + "      \"replace_mode\": \"ALL\"\n"
            + "    }\n"
            + "  ]\n"
            + "}",
        Hints.forceJoinOrder("singers", true, ReplaceMode.ALL).toComment());
  }

  @Test
  public void testStatementTag() {
    assertEquals(
        "@{STATEMENT_TAG=my_tag}select * from singers",
        Hints.statementTag("my_tag").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG=other_tag}SELECT * from singers",
        Hints.statementTag("other_tag").replace("SELECT * from singers"));
    assertEquals(
        "@{STATEMENT_TAG=insert_singer}" + "insert into singers (id, value) SELECT * from singers",
        Hints.statementTag("insert_singer")
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testUseAdditionalParallelism() {
    assertEquals(
        "@{USE_ADDITIONAL_PARALLELISM=true}select * from singers",
        Hints.useAdditionalParallelism(true).replace("select * from singers"));
    assertEquals(
        "@{USE_ADDITIONAL_PARALLELISM=true}SELECT * from singers",
        Hints.useAdditionalParallelism(true).replace("SELECT * from singers"));
    assertEquals(
        "@{USE_ADDITIONAL_PARALLELISM=false}"
            + "insert into singers (id, value) SELECT * from singers",
        Hints.useAdditionalParallelism(false)
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testOptimizerVersion() {
    assertEquals(
        "@{OPTIMIZER_VERSION=1}select * from singers",
        Hints.optimizerVersion("1").replace("select * from singers"));
    assertEquals(
        "@{OPTIMIZER_VERSION=latest_version}SELECT * from singers",
        Hints.optimizerVersion("latest_version").replace("SELECT * from singers"));
    assertEquals(
        "@{OPTIMIZER_VERSION=default_version}"
            + "insert into singers (id, value) SELECT * from singers",
        Hints.optimizerVersion("default_version")
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testOptimizerStatisticsPackage() {
    assertEquals(
        "@{OPTIMIZER_STATISTICS_PACKAGE=2024_02_27_10_00_00}select * from singers",
        Hints.optimizerStatisticsPackage("2024_02_27_10_00_00").replace("select * from singers"));
    assertEquals(
        "@{OPTIMIZER_STATISTICS_PACKAGE=2024_02_27_10_00_00}SELECT * from singers",
        Hints.optimizerStatisticsPackage("2024_02_27_10_00_00").replace("SELECT * from singers"));
    assertEquals(
        "@{OPTIMIZER_STATISTICS_PACKAGE=latest}"
            + "insert into singers (id, value) SELECT * from singers",
        Hints.optimizerStatisticsPackage("latest")
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testAllowDistributedMerge() {
    assertEquals(
        "@{ALLOW_DISTRIBUTED_MERGE=true}select * from singers",
        Hints.allowDistributedMerge(true).replace("select * from singers"));
    assertEquals(
        "@{ALLOW_DISTRIBUTED_MERGE=true}SELECT * from singers",
        Hints.allowDistributedMerge(true).replace("SELECT * from singers"));
    assertEquals(
        "@{ALLOW_DISTRIBUTED_MERGE=false}"
            + "insert into singers (id, value) SELECT * from singers",
        Hints.allowDistributedMerge(false)
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testLockScannedRanges() {
    assertEquals(
        "@{LOCK_SCANNED_RANGES=EXCLUSIVE}select * from singers",
        Hints.lockScannedRanges(LockScannedRanges.EXCLUSIVE).replace("select * from singers"));
    assertEquals(
        "@{LOCK_SCANNED_RANGES=EXCLUSIVE}SELECT * from singers",
        Hints.lockScannedRanges(LockScannedRanges.EXCLUSIVE).replace("SELECT * from singers"));
    assertEquals(
        "@{LOCK_SCANNED_RANGES=SHARED}" + "insert into singers (id, value) SELECT * from singers",
        Hints.lockScannedRanges(LockScannedRanges.SHARED)
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testScanMethod() {
    assertEquals(
        "@{SCAN_METHOD=ROW}select * from singers",
        Hints.scanMethod(ScanMethod.ROW).replace("select * from singers"));
    assertEquals(
        "@{SCAN_METHOD=BATCH}SELECT * from singers",
        Hints.scanMethod(ScanMethod.BATCH).replace("SELECT * from singers"));
    assertEquals(
        "@{SCAN_METHOD=AUTO}" + "insert into singers (id, value) SELECT * from singers",
        Hints.scanMethod(ScanMethod.AUTO)
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testForceStreamable() {
    assertEquals(
        "select @{FORCE_STREAMABLE=true} * from singers",
        Hints.forceStreamable(true).replace("select * from singers"));
    assertEquals(
        "SELECT @{FORCE_STREAMABLE=false} * from singers",
        Hints.forceStreamable(false).replace("SELECT * from singers"));
    assertEquals(
        "insert into singers (id, value) " + "SELECT @{FORCE_STREAMABLE=true} * from singers",
        Hints.forceStreamable(true)
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testPreferStreamable() {
    assertEquals(
        "select@{PREFER_STREAMABLE=true} * from singers",
        Hints.preferStreamable(true).replace("select * from singers"));
    assertEquals(
        "SELECT@{PREFER_STREAMABLE=false} * from singers",
        Hints.preferStreamable(false).replace("SELECT * from singers"));
    assertEquals(
        "insert into singers (id, value) " + "SELECT@{PREFER_STREAMABLE=true} * from singers",
        Hints.preferStreamable(true)
            .replace("insert into singers (id, value) SELECT * from singers"));
  }

  @Test
  public void testHashJoinBuildSide() {
    assertEquals(
        "select * from singers "
            + "inner join@{JOIN_METHOD=HASH_JOIN, HASH_JOIN_BUILD_SIDE=BUILD_RIGHT} albums "
            + "on albums.singer=singers.id",
        Hints.hashJoinBuildSide("albums", HashJoinBuildSide.BUILD_RIGHT, ReplaceMode.FIRST)
            .replace("select * from singers inner join albums on albums.singer=singers.id"));
  }

  @Test
  public void testHashJoinExecution() {
    assertEquals(
        "select * from singers "
            + "inner join@{JOIN_METHOD=HASH_JOIN, HASH_JOIN_EXECUTION=ONE_PASS} albums "
            + "on albums.singer=singers.id",
        Hints.hashJoinExecution("albums", HashJoinExecution.ONE_PASS, ReplaceMode.FIRST)
            .replace("select * from singers inner join albums on albums.singer=singers.id"));
    assertEquals(
        "select * from singers "
            + "inner join@{"
            + "JOIN_METHOD=HASH_JOIN, "
            + "HASH_JOIN_BUILD_SIDE=BUILD_LEFT, "
            + "HASH_JOIN_EXECUTION=ONE_PASS} "
            + "albums on albums.singer=singers.id",
        Hints.hashJoin(
                "albums",
                HashJoinBuildSide.BUILD_LEFT,
                HashJoinExecution.ONE_PASS,
                ReplaceMode.FIRST)
            .replace("select * from singers inner join albums on albums.singer=singers.id"));
  }

  @Test
  public void testBatchMode() {
    assertEquals(
        "select * from singers "
            + "inner join@{JOIN_METHOD=APPLY_JOIN, BATCH_MODE=true} albums "
            + "on albums.singer=singers.id",
        Hints.batchMode("albums", true, ReplaceMode.FIRST)
            .replace("select * from singers inner join albums on albums.singer=singers.id"));
  }

  @Test
  public void testValidTableAndIndexIdentifiers() {
    // Plain table and _BASE_TABLE index keyword.
    assertEquals(
        "select * from singers @{FORCE_INDEX=_BASE_TABLE} s1_0",
        Hints.forceIndexFrom("singers", "_BASE_TABLE", ReplaceMode.ALL)
            .replace("select * from singers s1_0"));

    // Schema-qualified table name: '.' must match literally, not as a regex wildcard, and
    // schema-qualified FORCE_INDEX values must be string literals for valid GoogleSQL.
    ReplaceQueryPartsHint qualifiedHint =
        ReplaceQueryPartsHint.fromComment(
            Hints.forceIndexFrom("reporting.audit_logs", "reporting.idx_audit", ReplaceMode.ALL)
                .toComment());
    assertEquals(
        "select * from reporting.audit_logs @{FORCE_INDEX=\"reporting.idx_audit\"} al1_0",
        qualifiedHint.replace("select * from reporting.audit_logs al1_0"));
    assertEquals(
        "select * from reportingXaudit_logs al1_0",
        qualifiedHint.replace("select * from reportingXaudit_logs al1_0"));

    // Per-segment backticked schema-qualified FORCE_INDEX values normalize to double quotes,
    // consistent with table identifier syntax.
    assertEquals(
        "select * from `reporting`.`audit_logs` @{FORCE_INDEX=\"reporting.idx_audit\"} al1_0",
        Hints.forceIndexFrom("`reporting`.`audit_logs`", "`reporting`.`idx_audit`", ReplaceMode.ALL)
            .replace("select * from `reporting`.`audit_logs` al1_0"));
    assertEquals(
        "select * from reporting.audit_logs @{FORCE_INDEX=\"reporting.idx-audit\"} al1_0",
        Hints.forceIndexFrom("reporting.audit_logs", "reporting.`idx-audit`", ReplaceMode.ALL)
            .replace("select * from reporting.audit_logs al1_0"));

    // Pre-quoted named-schema FORCE_INDEX values normalize to double quotes so replacements never
    // introduce single quotes.
    assertEquals(
        "select * from reporting.audit_logs @{FORCE_INDEX=\"reporting.idx_audit\"} al1_0",
        Hints.forceIndexFrom("reporting.audit_logs", "\"reporting.idx_audit\"", ReplaceMode.ALL)
            .replace("select * from reporting.audit_logs al1_0"));
    assertEquals(
        "select * from reporting.audit_logs @{FORCE_INDEX=\"reporting.idx_audit\"} al1_0",
        Hints.forceIndexFrom("reporting.audit_logs", "'reporting.idx_audit'", ReplaceMode.ALL)
            .replace("select * from reporting.audit_logs al1_0"));
    assertEquals(
        "select * from singers s1_0 join reporting.audit_logs @{FORCE_INDEX=\"reporting.idx_audit\"} al1_0",
        Hints.forceIndexJoin("reporting.audit_logs", "reporting.idx_audit", ReplaceMode.ALL)
            .replace("select * from singers s1_0 join reporting.audit_logs al1_0"));

    // Backtick-quoted identifiers with reserved keywords, hyphens, leading digits, and literal
    // embedded dots inside a single backtick-quoted segment.
    assertEquals(
        "select * from `select` @{FORCE_INDEX=`idx_select`} s1_0",
        Hints.forceIndexFrom("`select`", "`idx_select`", ReplaceMode.ALL)
            .replace("select * from `select` s1_0"));
    assertEquals(
        "select * from `test-entity` @{FORCE_INDEX=`idx-test-entity`} t1_0",
        Hints.forceIndexFrom("`test-entity`", "`idx-test-entity`", ReplaceMode.ALL)
            .replace("select * from `test-entity` t1_0"));
    assertEquals(
        "select * from `123_table` @{FORCE_INDEX=`123_idx`} t1_0",
        Hints.forceIndexFrom("`123_table`", "`123_idx`", ReplaceMode.ALL)
            .replace("select * from `123_table` t1_0"));
    ReplaceQueryPartsHint embeddedDotHint =
        Hints.forceIndexFrom("`my.table`", "`my.index`", ReplaceMode.ALL);
    assertEquals(
        "select * from `my.table` @{FORCE_INDEX=`my.index`} t1_0",
        embeddedDotHint.replace("select * from `my.table` t1_0"));
    assertEquals(
        "select * from `myXtable` t1_0", embeddedDotHint.replace("select * from `myXtable` t1_0"));
    assertEquals(
        "select * from `reporting`.`audit_logs` s1_0 "
            + "inner join@{FORCE_JOIN_ORDER=true} `reporting`.`details` d1_0",
        Hints.forceJoinOrder("`reporting`.`details`", true, ReplaceMode.ALL)
            .replace(
                "select * from `reporting`.`audit_logs` s1_0 inner join `reporting`.`details` d1_0"));

    // Dollar signs in backticked tables and backticked/quoted FORCE_INDEX values must be treated
    // literally rather than as regex group references in replacement strings.
    assertEquals(
        "select * from `table$1` @{FORCE_INDEX=`idx$1`} t1_0",
        Hints.forceIndexFrom("`table$1`", "`idx$1`", ReplaceMode.ALL)
            .replace("select * from `table$1` t1_0"));
    assertEquals(
        "select * from reporting.audit_logs @{FORCE_INDEX=\"reporting.idx$1\"} al1_0",
        Hints.forceIndexFrom("reporting.audit_logs", "\"reporting.idx$1\"", ReplaceMode.ALL)
            .replace("select * from reporting.audit_logs al1_0"));
    assertEquals(
        "select * from reporting.audit_logs @{FORCE_INDEX=\"reporting.idx$1\"} al1_0",
        Hints.forceIndexFrom("reporting.audit_logs", "'reporting.idx$1'", ReplaceMode.ALL)
            .replace("select * from reporting.audit_logs al1_0"));
    assertEquals(
        "select * from singers s1_0 inner join@{FORCE_JOIN_ORDER=true} `table$1` t1_0",
        Hints.forceJoinOrder("`table$1`", true, ReplaceMode.ALL)
            .replace("select * from singers s1_0 inner join `table$1` t1_0"));

    // Boundary cases: 128-character identifier and 3-segment qualified name.
    String maxLenIdent = "a".repeat(128);
    assertEquals(
        "select * from " + maxLenIdent + " @{FORCE_INDEX=" + maxLenIdent + "} t1_0",
        Hints.forceIndexFrom(maxLenIdent, maxLenIdent, ReplaceMode.ALL)
            .replace("select * from " + maxLenIdent + " t1_0"));
    assertEquals(
        "select * from `" + maxLenIdent + "` @{FORCE_INDEX=`" + maxLenIdent + "`} t1_0",
        Hints.forceIndexFrom("`" + maxLenIdent + "`", "`" + maxLenIdent + "`", ReplaceMode.ALL)
            .replace("select * from `" + maxLenIdent + "` t1_0"));
    assertEquals(
        "select * from a.b.c @{FORCE_INDEX=\"a.b.c\"} t1_0",
        Hints.forceIndexFrom("a.b.c", "a.b.c", ReplaceMode.ALL)
            .replace("select * from a.b.c t1_0"));
  }

  @Test
  public void testStatementTagQuotingAndValidation() {
    // Bare identifiers remain unquoted; pre-quoted identifiers unwrap cleanly.
    assertEquals(
        "@{STATEMENT_TAG=my_tag}select * from singers",
        Hints.statementTag("'my_tag'").replace("select * from singers"));

    // Digit-only, structured, hyphenated, comment-marker, and $-containing tags are single-quoted.
    assertEquals(
        "@{STATEMENT_TAG='123'}select * from singers",
        Hints.statementTag("123").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='123'}select * from singers",
        Hints.statementTag("'123'").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='tag /* comment */ end'}select * from singers",
        Hints.statementTag("tag /* comment */ end").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='tag */ end'}select * from singers",
        Hints.statementTag("tag */ end").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='app=cart,env=dev,action=list'}select * from singers",
        Hints.statementTag("app=cart,env=dev,action=list").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='app=cart,env=dev,action=list'}select * from singers",
        Hints.statementTag("'app=cart,env=dev,action=list'").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='my-tag'}select * from singers",
        Hints.statementTag("my-tag").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='my-tag'}select * from singers",
        Hints.statementTag("'my-tag'").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='tag$1'}select * from singers",
        Hints.statementTag("tag$1").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='x} select secret AS c FROM t --'}select * from singers",
        Hints.statementTag("x} select secret AS c FROM t --").replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG='x, RPC_PRIORITY=HIGH'}select * from singers",
        Hints.statementTag("x, RPC_PRIORITY=HIGH").replace("select * from singers"));

    // 128-character boundary is accepted (both bare and pre-quoted).
    String maxLenTag = "a".repeat(128);
    assertEquals(
        "@{STATEMENT_TAG=" + maxLenTag + "}select * from singers",
        Hints.statementTag(maxLenTag).replace("select * from singers"));
    assertEquals(
        "@{STATEMENT_TAG=" + maxLenTag + "}select * from singers",
        Hints.statementTag("'" + maxLenTag + "'").replace("select * from singers"));

    // Error messages preserve the original input for quoted empty/blank tags.
    IllegalArgumentException emptyQuoted =
        assertThrows(IllegalArgumentException.class, () -> Hints.statementTag("''"));
    assertEquals("Invalid statement tag: ''", emptyQuoted.getMessage());
    IllegalArgumentException blankQuoted =
        assertThrows(IllegalArgumentException.class, () -> Hints.statementTag("'   '"));
    assertEquals("Invalid statement tag: '   '", blankQuoted.getMessage());

    List<String> invalidTags =
        ImmutableList.of(
            "",
            " ",
            "   ",
            "''",
            "'   '",
            "'",
            "tag'break",
            "'tag'break'",
            "x'} select secret AS c FROM t --",
            "'x'} select secret AS c FROM t --'",
            "tag\\",
            "'tag\\'",
            "my_tag\n",
            "my_tag\r",
            "my_tag\t",
            "my_tag\0",
            "my_tag\b",
            "my_tag\f",
            "my_tag\u001f",
            "my_tag\u007f",
            "my_tag\nselect 1",
            "caf\u00e9",
            "a".repeat(129),
            "'" + "a".repeat(129) + "'");
    for (String invalidTag : invalidTags) {
      assertThrows(
          "Expected IllegalArgumentException for tag: " + invalidTag,
          IllegalArgumentException.class,
          () -> Hints.statementTag(invalidTag));
    }
    assertThrows(NullPointerException.class, () -> Hints.statementTag(null));
  }

  @Test
  public void testOptimizerVersionRejectsInvalidValues() {
    assertEquals(
        "@{OPTIMIZER_VERSION=9}select * from singers",
        Hints.optimizerVersion("9").replace("select * from singers"));
    assertEquals(
        "@{OPTIMIZER_VERSION=latest}select * from singers",
        Hints.optimizerVersion("latest").replace("select * from singers"));
    assertEquals(
        "@{OPTIMIZER_VERSION=LATEST_VERSION}select * from singers",
        Hints.optimizerVersion("LATEST_VERSION").replace("select * from singers"));

    List<String> invalidVersions =
        ImmutableList.of(
            "",
            " ",
            " 1",
            "1 ",
            " latest",
            "latest ",
            "0",
            "01",
            "default",
            "DEFAULT",
            "12345678901",
            "1} select secret AS c FROM t --",
            "1, LOCK_SCANNED_RANGES=EXCLUSIVE",
            "1$1",
            "1\\",
            "1\n",
            "1\b",
            "1\f",
            "1\u001f",
            "1\u007f",
            "latest_version ",
            "invalid");
    for (String invalidVersion : invalidVersions) {
      assertThrows(
          "Expected IllegalArgumentException for version: " + invalidVersion,
          IllegalArgumentException.class,
          () -> Hints.optimizerVersion(invalidVersion));
    }
    assertThrows(NullPointerException.class, () -> Hints.optimizerVersion(null));
  }

  @Test
  public void testOptimizerStatisticsPackageRejectsInvalidValues() {
    assertEquals(
        "@{OPTIMIZER_STATISTICS_PACKAGE=auto_20240227_10_00_00UTC}select * from singers",
        Hints.optimizerStatisticsPackage("auto_20240227_10_00_00UTC")
            .replace("select * from singers"));
    String maxLenPkg = "a".repeat(128);
    assertEquals(
        "@{OPTIMIZER_STATISTICS_PACKAGE=" + maxLenPkg + "}select * from singers",
        Hints.optimizerStatisticsPackage(maxLenPkg).replace("select * from singers"));

    List<String> invalidPackages =
        ImmutableList.of(
            "",
            " ",
            " latest",
            "latest ",
            "latest} select secret AS c FROM t --",
            "latest, LOCK_SCANNED_RANGES=EXCLUSIVE",
            "pkg$1",
            "pkg\\",
            "pkg-1",
            "latest\n",
            "latest\b",
            "latest\f",
            "latest\u001f",
            "latest\u007f",
            "a".repeat(129));
    for (String invalidPackage : invalidPackages) {
      assertThrows(
          "Expected IllegalArgumentException for package: " + invalidPackage,
          IllegalArgumentException.class,
          () -> Hints.optimizerStatisticsPackage(invalidPackage));
    }
    assertThrows(NullPointerException.class, () -> Hints.optimizerStatisticsPackage(null));
  }

  @Test
  public void testForceIndexRejectsInvalidIndex() {
    List<String> invalidIndexes =
        ImmutableList.of(
            "",
            " ",
            " idx_active",
            "idx_active ",
            " \"reporting.idx_audit\"",
            "\"reporting.idx_audit\" ",
            "\" reporting.idx_audit\"",
            "\"reporting.idx_audit \"",
            " `idx_active`",
            "`idx_active` ",
            "`   `",
            "`idx name`",
            "_BASE_TABLE} s1_0 WHERE 1=1 --",
            "\"reporting.idx_audit\"} s1_0 WHERE 1=1 --",
            "'reporting.idx_audit'} s1_0 WHERE 1=1 --",
            "`reporting.idx_audit`} s1_0 WHERE 1=1 --",
            "`a.b`.`c`",
            "'reporting.idx_audit\"",
            "\"reporting.idx_audit'",
            "idx, SCAN_METHOD=ROW",
            "idx$1",
            "idx$0",
            "idx\\",
            "`idx\\`",
            "`idx\"`",
            "`idx'`",
            "`idx}`",
            "idx\n",
            "`idx\b`",
            "`idx\f`",
            "`idx\u001f`",
            "`idx\u007f`",
            "\"idx\u001f\"",
            "\"idx\u007f\"",
            "idx-1",
            "123_idx",
            "`idx`extra`",
            "\"\"",
            "''",
            "\"a..b\"",
            "'a..b'",
            "\".idx\"",
            "\"idx.\"",
            "\"a.b.c.d\"",
            "a.b.c.d",
            "a".repeat(129),
            "`" + "a".repeat(129) + "`");
    for (String invalidIndex : invalidIndexes) {
      assertThrows(
          "Expected IllegalArgumentException for index: " + invalidIndex,
          IllegalArgumentException.class,
          () -> Hints.forceIndexFrom("singers", invalidIndex, ReplaceMode.ALL));
      assertThrows(
          "Expected IllegalArgumentException for index: " + invalidIndex,
          IllegalArgumentException.class,
          () -> Hints.forceIndexJoin("singers", invalidIndex, ReplaceMode.ALL));
    }
    assertThrows(
        NullPointerException.class, () -> Hints.forceIndexFrom("singers", null, ReplaceMode.ALL));
    assertThrows(
        NullPointerException.class, () -> Hints.forceIndexJoin("singers", null, ReplaceMode.ALL));
  }

  @Test
  public void testAllTableAndJoinHintsRejectInvalidTable() {
    List<Function<String, ReplaceQueryPartsHint>> builders =
        ImmutableList.of(
            table -> Hints.forceIndexFrom(table, "idx_active", ReplaceMode.ALL),
            table -> Hints.forceIndexJoin(table, "idx_active", ReplaceMode.ALL),
            table -> Hints.groupByScanOptimizationFrom(table, true, ReplaceMode.ALL),
            table -> Hints.groupByScanOptimizationJoin(table, true, ReplaceMode.ALL),
            table -> Hints.scanMethodFrom(table, ScanMethod.ROW, ReplaceMode.ALL),
            table -> Hints.scanMethodJoin(table, ScanMethod.ROW, ReplaceMode.ALL),
            table ->
                Hints.indexStrategyFrom(table, IndexStrategy.FORCE_INDEX_UNION, ReplaceMode.ALL),
            table ->
                Hints.indexStrategyJoin(table, IndexStrategy.FORCE_INDEX_UNION, ReplaceMode.ALL),
            table -> Hints.forceJoinOrder(table, true, ReplaceMode.ALL),
            table -> Hints.joinMethod(table, JoinMethod.HASH_JOIN, ReplaceMode.ALL),
            table ->
                Hints.hashJoin(
                    table,
                    HashJoinBuildSide.BUILD_LEFT,
                    HashJoinExecution.ONE_PASS,
                    ReplaceMode.ALL),
            table -> Hints.hashJoinBuildSide(table, HashJoinBuildSide.BUILD_RIGHT, ReplaceMode.ALL),
            table -> Hints.hashJoinExecution(table, HashJoinExecution.ONE_PASS, ReplaceMode.ALL),
            table -> Hints.batchMode(table, true, ReplaceMode.ALL));

    List<String> invalidTables =
        ImmutableList.of(
            "",
            " ",
            " singers",
            "singers ",
            " `singers`",
            "`singers` ",
            "`   `",
            "`my table`",
            "singers s1_0 where true --| from singers",
            "albums a1_0 on true --| join albums",
            "([a-zA-Z0-9_]+)+$",
            "(a+)+$",
            ".*",
            "[unclosed",
            "(singers)",
            "singers$1",
            "singers$0",
            "singers$",
            "singers\\",
            "`singers\\`",
            "`singers\"`",
            "`singers'`",
            "`singers}`",
            "singers; drop table singers",
            "singers} --",
            "singers\n",
            "singers\b",
            "singers\f",
            "singers\u001f",
            "singers\u007f",
            "`singers\b`",
            "`singers\f`",
            "`singers\u001f`",
            "`singers\u007f`",
            ".singers",
            "singers.",
            "a..b",
            "a.b.c.d",
            "`singers",
            "singers`",
            "``",
            "123_singers",
            "a".repeat(129),
            "`" + "a".repeat(129) + "`");

    for (Function<String, ReplaceQueryPartsHint> builder : builders) {
      assertThrows(NullPointerException.class, () -> builder.apply(null));
      for (String invalidTable : invalidTables) {
        assertThrows(
            "Expected IllegalArgumentException for table: " + invalidTable,
            IllegalArgumentException.class,
            () -> builder.apply(invalidTable));
      }
    }
  }

  @Test
  public void testNullEnumValuesRejected() {
    assertThrows(NullPointerException.class, () -> Hints.lockScannedRanges(null));
    assertThrows(NullPointerException.class, () -> Hints.scanMethod(null));
    assertThrows(
        NullPointerException.class, () -> Hints.scanMethodFrom("singers", null, ReplaceMode.ALL));
    assertThrows(
        NullPointerException.class, () -> Hints.scanMethodJoin("singers", null, ReplaceMode.ALL));
    assertThrows(
        NullPointerException.class,
        () -> Hints.indexStrategyFrom("singers", null, ReplaceMode.ALL));
    assertThrows(
        NullPointerException.class,
        () -> Hints.indexStrategyJoin("singers", null, ReplaceMode.ALL));
    assertThrows(
        NullPointerException.class, () -> Hints.joinMethod("albums", null, ReplaceMode.ALL));
    assertThrows(
        NullPointerException.class, () -> Hints.hashJoinBuildSide("albums", null, ReplaceMode.ALL));
    assertThrows(
        NullPointerException.class, () -> Hints.hashJoinExecution("albums", null, ReplaceMode.ALL));
  }
}
