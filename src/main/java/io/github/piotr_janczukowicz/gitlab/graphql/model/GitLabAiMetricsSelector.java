package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiMetricsSelector {

    <R extends @Nullable Object> @Nullable R agentPlatform(
            GitLabAiMetricsAgentPlatformFilter filter, Function<GitLabAgentPlatformMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R agentPlatform(Function<GitLabAgentPlatformMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R chat(Function<GitLabDuoChatMetricsSelector, R> selection);

    @Nullable Integer codeContributorsCount();

    <R extends @Nullable Object> @Nullable R codeReview(Function<GitLabCodeReviewMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R codeSuggestions(
            GitLabAiMetricsCodeSuggestionsFilter filter, Function<GitLabCodeSuggestionMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R codeSuggestions(
            Function<GitLabCodeSuggestionMetricsSelector, R> selection);

    @Nullable Integer duoChatContributorsCount();

    @Nullable Integer duoUsedCount();

    <R extends @Nullable Object> @Nullable R mcp(Function<GitLabMcpMetricsSelector, R> selection);

    @Nullable Integer rootCauseAnalysisUsersCount();

    <R extends @Nullable Object> @Nullable R troubleshoot(Function<GitLabTroubleshootJobMetricsSelector, R> selection);
}
