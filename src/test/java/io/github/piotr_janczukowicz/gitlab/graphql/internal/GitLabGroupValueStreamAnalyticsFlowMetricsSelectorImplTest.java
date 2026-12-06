package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"cycleTime\":{\"identifier\": \"x\"}" + ","
            + "\"deploymentCount\":{\"identifier\": \"x\"}" + "," + "\"issueCount\":{\"identifier\": \"x\"}" + ","
            + "\"issuesCompletedCount\":{\"identifier\": \"x\"}" + "," + "\"leadTime\":{\"identifier\": \"x\"}" + ","
            + "\"timeToMerge\":{\"identifier\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cycleTime(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder.builder()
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
                        .projectIds(List.of("x"))
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.deploymentCount(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder.builder()
                        .projectIds(List.of("x"))
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.issueCount(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder.builder()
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
                        .projectIds(List.of("x"))
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.issuesCompletedCount(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder.builder()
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
                        .projectIds(List.of("x"))
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.leadTime(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder.builder()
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
                        .projectIds(List.of("x"))
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.timeToMerge(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername("x")
                        .milestoneTitle("x")
                        .labelNames(List.of("x"))
                        .projectIds(List.of("x"))
                        .build(),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cycleTime(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                GitLabValueStreamAnalyticsMetricSelector::identifier));
        values.add(selector.deploymentCount(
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
        final GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImpl::new,
                GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImpl::new,
                GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x");
    }
}
