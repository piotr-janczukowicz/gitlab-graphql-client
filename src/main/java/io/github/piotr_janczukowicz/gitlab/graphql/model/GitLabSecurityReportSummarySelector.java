package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityReportSummarySelector {

    <R extends @Nullable Object> @Nullable R apiFuzzing(
            Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R clusterImageScanning(
            Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R containerScanning(
            Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R containerScanningForRegistry(
            Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R coverageFuzzing(
            Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dast(Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dependencyScanning(
            Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R generic(Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sarif(Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sast(Function<GitLabSecurityReportSummarySectionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R secretDetection(
            Function<GitLabSecurityReportSummarySectionSelector, R> selection);
}
