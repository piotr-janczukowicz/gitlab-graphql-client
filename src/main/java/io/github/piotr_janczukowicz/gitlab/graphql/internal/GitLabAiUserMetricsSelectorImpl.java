package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabChatUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeReviewUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeSuggestionsUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessagingUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExplainCodeUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExplainVulnerabilityUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFeatureDiscoveryUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFixCodeUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFixPipelineUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGenerateMergeCommitMessageUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMcpUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefactorCodeUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequestDuoVulnerabilityResolutionUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSummarizeNewMergeRequestUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSummarizeReviewUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTroubleshootJobUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWriteTestsUserMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiUserMetricsSelectorImpl implements GitLabAiUserMetricsSelector {

    private final Cursor cursor;

    GitLabAiUserMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPlatform(
            final Function<GitLabAgentPlatformUserMetricsSelector, R> selection) {
        return cursor.object(
                "agentPlatform", child -> selection.apply(new GitLabAgentPlatformUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiCatalog(
            final Function<GitLabAiCatalogUserMetricsSelector, R> selection) {
        return cursor.object("aiCatalog", child -> selection.apply(new GitLabAiCatalogUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R chat(final Function<GitLabChatUserMetricsSelector, R> selection) {
        return cursor.object("chat", child -> selection.apply(new GitLabChatUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeReview(
            final Function<GitLabCodeReviewUserMetricsSelector, R> selection) {
        return cursor.object(
                "codeReview", child -> selection.apply(new GitLabCodeReviewUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeSuggestions(
            final Function<GitLabCodeSuggestionsUserMetricsSelector, R> selection) {
        return cursor.object(
                "codeSuggestions", child -> selection.apply(new GitLabCodeSuggestionsUserMetricsSelectorImpl(child)));
    }

    @Deprecated(since = "18.7")
    @Override
    public @Nullable Integer codeSuggestionsAcceptedCount() {
        return cursor.scalar("codeSuggestionsAcceptedCount", LeafType.INT);
    }

    @Deprecated(since = "18.7")
    @Override
    public @Nullable Integer duoChatInteractionsCount() {
        return cursor.scalar("duoChatInteractionsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoMessaging(
            final Function<GitLabDuoMessagingUserMetricsSelector, R> selection) {
        return cursor.object(
                "duoMessaging", child -> selection.apply(new GitLabDuoMessagingUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoWorkflow(
            final Function<GitLabDuoWorkflowUserMetricsSelector, R> selection) {
        return cursor.object(
                "duoWorkflow", child -> selection.apply(new GitLabDuoWorkflowUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R explainCode(
            final Function<GitLabExplainCodeUserMetricsSelector, R> selection) {
        return cursor.object(
                "explainCode", child -> selection.apply(new GitLabExplainCodeUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R explainVulnerability(
            final Function<GitLabExplainVulnerabilityUserMetricsSelector, R> selection) {
        return cursor.object(
                "explainVulnerability",
                child -> selection.apply(new GitLabExplainVulnerabilityUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R featureDiscovery(
            final Function<GitLabFeatureDiscoveryUserMetricsSelector, R> selection) {
        return cursor.object(
                "featureDiscovery", child -> selection.apply(new GitLabFeatureDiscoveryUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R fixCode(
            final Function<GitLabFixCodeUserMetricsSelector, R> selection) {
        return cursor.object("fixCode", child -> selection.apply(new GitLabFixCodeUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R fixPipeline(
            final Function<GitLabFixPipelineUserMetricsSelector, R> selection) {
        return cursor.object(
                "fixPipeline", child -> selection.apply(new GitLabFixPipelineUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R generateMergeCommitMessage(
            final Function<GitLabGenerateMergeCommitMessageUserMetricsSelector, R> selection) {
        return cursor.object(
                "generateMergeCommitMessage",
                child -> selection.apply(new GitLabGenerateMergeCommitMessageUserMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate lastDuoActivityOn() {
        return cursor.scalar("lastDuoActivityOn", LeafType.LOCAL_DATE);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mcp(final Function<GitLabMcpUserMetricsSelector, R> selection) {
        return cursor.object("mcp", child -> selection.apply(new GitLabMcpUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R refactorCode(
            final Function<GitLabRefactorCodeUserMetricsSelector, R> selection) {
        return cursor.object(
                "refactorCode", child -> selection.apply(new GitLabRefactorCodeUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R requestDuoVulnerabilityResolution(
            final Function<GitLabRequestDuoVulnerabilityResolutionUserMetricsSelector, R> selection) {
        return cursor.object(
                "requestDuoVulnerabilityResolution",
                child -> selection.apply(new GitLabRequestDuoVulnerabilityResolutionUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R summarizeNewMergeRequest(
            final Function<GitLabSummarizeNewMergeRequestUserMetricsSelector, R> selection) {
        return cursor.object(
                "summarizeNewMergeRequest",
                child -> selection.apply(new GitLabSummarizeNewMergeRequestUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R summarizeReview(
            final Function<GitLabSummarizeReviewUserMetricsSelector, R> selection) {
        return cursor.object(
                "summarizeReview", child -> selection.apply(new GitLabSummarizeReviewUserMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer totalEventCount() {
        return cursor.scalar("totalEventCount", LeafType.INT);
    }

    @Deprecated(since = "19.1")
    @Override
    public <R extends @Nullable Object> @Nullable R troubleshootJob(
            final Function<GitLabTroubleshootJobUserMetricsSelector, R> selection) {
        return cursor.object(
                "troubleshootJob", child -> selection.apply(new GitLabTroubleshootJobUserMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabAddOnUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabAddOnUserSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R writeTests(
            final Function<GitLabWriteTestsUserMetricsSelector, R> selection) {
        return cursor.object(
                "writeTests", child -> selection.apply(new GitLabWriteTestsUserMetricsSelectorImpl(child)));
    }
}
