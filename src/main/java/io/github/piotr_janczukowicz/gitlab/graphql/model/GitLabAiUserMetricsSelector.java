package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiUserMetricsSelector {

    <R extends @Nullable Object> @Nullable R agentPlatform(
            Function<GitLabAgentPlatformUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R aiCatalog(Function<GitLabAiCatalogUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R chat(Function<GitLabChatUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R codeReview(Function<GitLabCodeReviewUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R codeSuggestions(
            Function<GitLabCodeSuggestionsUserMetricsSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.7")
    @Nullable Integer codeSuggestionsAcceptedCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.7")
    @Nullable Integer duoChatInteractionsCount();

    <R extends @Nullable Object> @Nullable R duoMessaging(Function<GitLabDuoMessagingUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duoWorkflow(Function<GitLabDuoWorkflowUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R explainCode(Function<GitLabExplainCodeUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R explainVulnerability(
            Function<GitLabExplainVulnerabilityUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R featureDiscovery(
            Function<GitLabFeatureDiscoveryUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R fixCode(Function<GitLabFixCodeUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R fixPipeline(Function<GitLabFixPipelineUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R generateMergeCommitMessage(
            Function<GitLabGenerateMergeCommitMessageUserMetricsSelector, R> selection);

    @Nullable LocalDate lastDuoActivityOn();

    <R extends @Nullable Object> @Nullable R mcp(Function<GitLabMcpUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R refactorCode(Function<GitLabRefactorCodeUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requestDuoVulnerabilityResolution(
            Function<GitLabRequestDuoVulnerabilityResolutionUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R summarizeNewMergeRequest(
            Function<GitLabSummarizeNewMergeRequestUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R summarizeReview(
            Function<GitLabSummarizeReviewUserMetricsSelector, R> selection);

    @Nullable Integer totalEventCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.1")
    <R extends @Nullable Object> @Nullable R troubleshootJob(
            Function<GitLabTroubleshootJobUserMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabAddOnUserSelector, R> selection);

    <R extends @Nullable Object> @Nullable R writeTests(Function<GitLabWriteTestsUserMetricsSelector, R> selection);
}
