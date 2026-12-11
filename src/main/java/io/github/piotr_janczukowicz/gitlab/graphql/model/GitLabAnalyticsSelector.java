package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAnalyticsSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant agentPlatformCreditsSyncedAt(GitLabAnalyticsAgentPlatformCreditsSyncedAtFilter filter);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant agentPlatformCreditsSyncedAt();

    <R extends @Nullable Object> @Nullable R agentPlatformSessions(
            GitLabAnalyticsAgentPlatformSessionsFilter filter,
            Function<GitLabAgentPlatformSessionsAggregationScopeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R agentPlatformSessions(
            Function<GitLabAgentPlatformSessionsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R contributions(
            GitLabAnalyticsContributionsFilter filter,
            Function<GitLabContributionsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R contributions(
            Function<GitLabContributionsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deployments(
            GitLabAnalyticsDeploymentsFilter filter, Function<GitLabDeploymentsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R deployments(
            Function<GitLabDeploymentsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R doraMetrics(
            GitLabAnalyticsDoraMetricsFilter filter, Function<GitLabDoraMetricsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R doraMetrics(
            Function<GitLabDoraMetricsAggregationScopeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duoCodeSuggestions(
            GitLabAnalyticsDuoCodeSuggestionsFilter filter,
            Function<GitLabDuoCodeSuggestionsAggregationScopeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duoCodeSuggestions(
            Function<GitLabDuoCodeSuggestionsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoToolCalls(
            GitLabAnalyticsDuoToolCallsFilter filter,
            Function<GitLabDuoToolCallsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoToolCalls(
            Function<GitLabDuoToolCallsAggregationScopeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duoUsageEvents(
            GitLabAnalyticsDuoUsageEventsFilter filter,
            Function<GitLabDuoUsageEventsAggregationScopeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duoUsageEvents(
            Function<GitLabDuoUsageEventsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoWorkflows(
            GitLabAnalyticsDuoWorkflowsFilter filter,
            Function<GitLabDuoWorkflowsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R duoWorkflows(
            Function<GitLabDuoWorkflowsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequests(
            GitLabAnalyticsMergeRequestsFilter filter,
            Function<GitLabMergeRequestsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R mergeRequests(
            Function<GitLabMergeRequestsAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pipelines(
            GitLabAnalyticsPipelinesFilter filter, Function<GitLabPipelinesAggregationScopeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pipelines(Function<GitLabPipelinesAggregationScopeSelector, R> selection);
}
