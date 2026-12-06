package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformMetricsNotInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMetricsAgentPlatformFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMetricsCodeSuggestionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeReviewMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeSuggestionMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoChatMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMcpMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTroubleshootJobMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiMetricsSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"agentPlatform\":{\"clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount\": 1}" + ","
            + "\"chat\":{\"completeDuoChatResponseEventCount\": 1}" + "," + "\"codeContributorsCount\":1" + ","
            + "\"codeReview\":{\"approveMergeRequestDuoCodeReviewEventCount\": 1}" + ","
            + "\"codeSuggestions\":{\"acceptedCount\": 1}" + "," + "\"duoChatContributorsCount\":1" + ","
            + "\"duoUsedCount\":1" + "," + "\"mcp\":{\"finishMcpToolCallEventCount\": 1}" + ","
            + "\"rootCauseAnalysisUsersCount\":1" + "," + "\"troubleshoot\":{\"troubleshootJobEventCount\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabAiMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPlatform(
                GitLabAiMetricsAgentPlatformFilterBuilder.builder()
                        .flowTypes(List.of("x"))
                        .not(GitLabAgentPlatformMetricsNotInputBuilder.builder().build())
                        .build(),
                GitLabAgentPlatformMetricsSelector::clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount));
        values.add(selector.chat(GitLabDuoChatMetricsSelector::completeDuoChatResponseEventCount));
        values.add(selector.codeContributorsCount());
        values.add(selector.codeReview(GitLabCodeReviewMetricsSelector::approveMergeRequestDuoCodeReviewEventCount));
        values.add(selector.codeSuggestions(
                GitLabAiMetricsCodeSuggestionsFilterBuilder.builder()
                        .ideNames(List.of("x"))
                        .languages(List.of("x"))
                        .build(),
                GitLabCodeSuggestionMetricsSelector::acceptedCount));
        values.add(selector.duoChatContributorsCount());
        values.add(selector.duoUsedCount());
        values.add(selector.mcp(GitLabMcpMetricsSelector::finishMcpToolCallEventCount));
        values.add(selector.rootCauseAnalysisUsersCount());
        values.add(selector.troubleshoot(GitLabTroubleshootJobMetricsSelector::troubleshootJobEventCount));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAiMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPlatform(
                GitLabAgentPlatformMetricsSelector::clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount));
        values.add(selector.codeSuggestions(GitLabCodeSuggestionMetricsSelector::acceptedCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiMetricsSelectorImpl::new, GitLabAiMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, 1, 1, 1, 1, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAiMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiMetricsSelectorImpl::new, GitLabAiMetricsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
