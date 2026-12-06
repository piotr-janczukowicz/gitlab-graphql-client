package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformUserMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogUserMetricsSelector;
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
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAiUserMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"agentPlatform\":{\"agentPlatformSessionCreatedEventCount\": 1}"
            + "," + "\"aiCatalog\":{\"lastDuoActivityOn\": \"2024-05-01\"}" + ","
            + "\"chat\":{\"completeDuoChatResponseEventCount\": 1}" + ","
            + "\"codeReview\":{\"approveMergeRequestDuoCodeReviewEventCount\": 1}" + ","
            + "\"codeSuggestions\":{\"codeSuggestionAcceptedInIdeEventCount\": 1}" + ","
            + "\"codeSuggestionsAcceptedCount\":1" + "," + "\"duoChatInteractionsCount\":1" + ","
            + "\"duoMessaging\":{\"aiDuoMessagingFeedbackSubmittedEventCount\": 1}" + ","
            + "\"duoWorkflow\":{\"duoWorkflowWorkloadCompletedEventCount\": 1}" + ","
            + "\"explainCode\":{\"explainCodeEventCount\": 1}" + ","
            + "\"explainVulnerability\":{\"explainVulnerabilityEventCount\": 1}" + ","
            + "\"featureDiscovery\":{\"lastDuoActivityOn\": \"2024-05-01\"}" + ","
            + "\"fixCode\":{\"fixCodeEventCount\": 1}" + ","
            + "\"fixPipeline\":{\"fixPipelineSuggestionAppliedEventCount\": 1}" + ","
            + "\"generateMergeCommitMessage\":{\"generateMergeCommitMessageEventCount\": 1}" + ","
            + "\"lastDuoActivityOn\":\"2024-05-01\"" + "," + "\"mcp\":{\"finishMcpToolCallEventCount\": 1}" + ","
            + "\"refactorCode\":{\"lastDuoActivityOn\": \"2024-05-01\"}" + ","
            + "\"requestDuoVulnerabilityResolution\":{\"lastDuoActivityOn\": \"2024-05-01\"}" + ","
            + "\"summarizeNewMergeRequest\":{\"lastDuoActivityOn\": \"2024-05-01\"}" + ","
            + "\"summarizeReview\":{\"lastDuoActivityOn\": \"2024-05-01\"}" + "," + "\"totalEventCount\":1" + ","
            + "\"troubleshootJob\":{\"lastDuoActivityOn\": \"2024-05-01\"}" + "," + "\"user\":{\"active\": true}" + ","
            + "\"writeTests\":{\"lastDuoActivityOn\": \"2024-05-01\"}" + "}";

    private static List<Object> readWithArguments(final GitLabAiUserMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.agentPlatform(GitLabAgentPlatformUserMetricsSelector::agentPlatformSessionCreatedEventCount));
        values.add(selector.aiCatalog(GitLabAiCatalogUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.chat(GitLabChatUserMetricsSelector::completeDuoChatResponseEventCount));
        values.add(
                selector.codeReview(GitLabCodeReviewUserMetricsSelector::approveMergeRequestDuoCodeReviewEventCount));
        values.add(selector.codeSuggestions(
                GitLabCodeSuggestionsUserMetricsSelector::codeSuggestionAcceptedInIdeEventCount));
        values.add(selector.codeSuggestionsAcceptedCount());
        values.add(selector.duoChatInteractionsCount());
        values.add(selector.duoMessaging(
                GitLabDuoMessagingUserMetricsSelector::aiDuoMessagingFeedbackSubmittedEventCount));
        values.add(selector.duoWorkflow(GitLabDuoWorkflowUserMetricsSelector::duoWorkflowWorkloadCompletedEventCount));
        values.add(selector.explainCode(GitLabExplainCodeUserMetricsSelector::explainCodeEventCount));
        values.add(selector.explainVulnerability(
                GitLabExplainVulnerabilityUserMetricsSelector::explainVulnerabilityEventCount));
        values.add(selector.featureDiscovery(GitLabFeatureDiscoveryUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.fixCode(GitLabFixCodeUserMetricsSelector::fixCodeEventCount));
        values.add(selector.fixPipeline(GitLabFixPipelineUserMetricsSelector::fixPipelineSuggestionAppliedEventCount));
        values.add(selector.generateMergeCommitMessage(
                GitLabGenerateMergeCommitMessageUserMetricsSelector::generateMergeCommitMessageEventCount));
        values.add(selector.lastDuoActivityOn());
        values.add(selector.mcp(GitLabMcpUserMetricsSelector::finishMcpToolCallEventCount));
        values.add(selector.refactorCode(GitLabRefactorCodeUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.requestDuoVulnerabilityResolution(
                GitLabRequestDuoVulnerabilityResolutionUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.summarizeNewMergeRequest(
                GitLabSummarizeNewMergeRequestUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.summarizeReview(GitLabSummarizeReviewUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.totalEventCount());
        values.add(selector.troubleshootJob(GitLabTroubleshootJobUserMetricsSelector::lastDuoActivityOn));
        values.add(selector.user(GitLabAddOnUserSelector::active));
        values.add(selector.writeTests(GitLabWriteTestsUserMetricsSelector::lastDuoActivityOn));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiUserMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiUserMetricsSelectorImpl::new, GitLabAiUserMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        LocalDate.of(2024, 5, 1),
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        LocalDate.of(2024, 5, 1),
                        1,
                        1,
                        1,
                        LocalDate.of(2024, 5, 1),
                        1,
                        LocalDate.of(2024, 5, 1),
                        LocalDate.of(2024, 5, 1),
                        LocalDate.of(2024, 5, 1),
                        LocalDate.of(2024, 5, 1),
                        1,
                        LocalDate.of(2024, 5, 1),
                        true,
                        LocalDate.of(2024, 5, 1));
    }
}
