package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabProjectValueStreamAnalyticsFlowMetricsSelector {

    <R extends @Nullable Object> @Nullable R cycleTime(
            Instant from,
            Instant to,
            GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilter filter,
            Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R cycleTime(
            Instant from, Instant to, Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R deploymentCount(
            Instant from, Instant to, Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueCount(
            Instant from,
            Instant to,
            GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilter filter,
            Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issueCount(
            Instant from, Instant to, Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issuesCompletedCount(
            Instant from,
            Instant to,
            GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter filter,
            Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R issuesCompletedCount(
            Instant from, Instant to, Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R leadTime(
            Instant from,
            Instant to,
            GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilter filter,
            Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R leadTime(
            Instant from, Instant to, Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timeToMerge(
            Instant from,
            Instant to,
            GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter filter,
            Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timeToMerge(
            Instant from, Instant to, Function<GitLabValueStreamAnalyticsMetricSelector, R> selection);
}
