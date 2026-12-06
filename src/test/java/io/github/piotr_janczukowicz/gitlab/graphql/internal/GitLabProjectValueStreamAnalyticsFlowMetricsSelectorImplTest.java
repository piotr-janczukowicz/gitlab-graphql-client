package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"cycleTime\":{\"identifier\": \"x\"}" + ","
            + "\"deploymentCount\":{\"identifier\": \"x\"}" + "," + "\"issueCount\":{\"identifier\": \"x\"}" + ","
            + "\"issuesCompletedCount\":{\"identifier\": \"x\"}" + "," + "\"leadTime\":{\"identifier\": \"x\"}" + ","
            + "\"timeToMerge\":{\"identifier\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cycleTime(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername("x")
                        .milestoneTitle("x")
                        .labelNames(List.of("x"))
                        .epicId("x")
                        .iterationId("x")
                        .weight(1)
                        .myReactionEmoji("x")
                        .not(GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder()
                                .build())
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.deploymentCount(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.issueCount(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername("x")
                        .milestoneTitle("x")
                        .labelNames(List.of("x"))
                        .epicId("x")
                        .iterationId("x")
                        .weight(1)
                        .myReactionEmoji("x")
                        .not(GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder()
                                .build())
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.issuesCompletedCount(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername("x")
                        .milestoneTitle("x")
                        .labelNames(List.of("x"))
                        .epicId("x")
                        .iterationId("x")
                        .weight(1)
                        .myReactionEmoji("x")
                        .not(GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder()
                                .build())
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.leadTime(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername("x")
                        .milestoneTitle("x")
                        .labelNames(List.of("x"))
                        .epicId("x")
                        .iterationId("x")
                        .weight(1)
                        .myReactionEmoji("x")
                        .not(GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder()
                                .build())
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.timeToMerge(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername("x")
                        .milestoneTitle("x")
                        .labelNames(List.of("x"))
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cycleTime(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.issueCount(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.issuesCompletedCount(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.leadTime(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.timeToMerge(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImpl::new,
                GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImpl::new,
                GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x");
    }
}
