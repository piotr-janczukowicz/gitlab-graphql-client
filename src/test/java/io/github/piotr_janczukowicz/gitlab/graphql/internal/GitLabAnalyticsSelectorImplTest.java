package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationScopeInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsAgentPlatformSessionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsContributionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDoraMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoCodeSuggestionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoToolCallsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoUsageEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoWorkflowsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsPipelinesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAnalyticsSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"agentPlatformCreditsSyncedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"agentPlatformSessions\":{\"aggregated\": {\"nodes\": [{\"completionRate\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"contributions\":{\"aggregated\": {\"nodes\": [{\"totalCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"deployments\":{\"aggregated\": {\"nodes\": [{\"canceledRate\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"doraMetrics\":{\"aggregated\": {\"nodes\": [{\"changeFailureRate\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"duoCodeSuggestions\":{\"aggregated\": {\"nodes\": [{\"acceptanceRate\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"duoToolCalls\":{\"aggregated\": {\"nodes\": [{\"readOnlySessionsCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"duoUsageEvents\":{\"aggregated\": {\"nodes\": [{\"featuresCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"duoWorkflows\":{\"aggregated\": {\"nodes\": [{\"churnedUsersCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"mergeRequests\":{\"aggregated\": {\"nodes\": [{\"acceptanceRate\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + ","
            + "\"pipelines\":{\"aggregated\": {\"nodes\": [{\"durationQuantile\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabAnalyticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.agentPlatformCreditsSyncedAt(GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .build()));
        values.add(selector.agentPlatformSessions(
                GitLabAnalyticsAgentPlatformSessionsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .userId(List.of("x"))
                        .userIdNot(List.of("x"))
                        .flowType(List.of("x"))
                        .flowTypeNot(List.of("x"))
                        .projectId(List.of("x"))
                        .projectIdNot(List.of("x"))
                        .createdEventAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdEventAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.aggregated(
                        Paging.first(1), GitLabAgentPlatformSessionsAggregationResponseSelector::completionRate)));
        values.add(selector.contributions(
                GitLabAnalyticsContributionsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .authorId(List.of("x"))
                        .authorIdNot(List.of("x"))
                        .createdAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child ->
                        child.aggregated(Paging.first(1), GitLabContributionsAggregationResponseSelector::totalCount)));
        values.add(selector.deployments(
                GitLabAnalyticsDeploymentsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .status(List.of("x"))
                        .statusNot(List.of("x"))
                        .environmentId(List.of("x"))
                        .environmentIdNot(List.of("x"))
                        .ref(List.of("x"))
                        .refNot(List.of("x"))
                        .userId(List.of("x"))
                        .userIdNot(List.of("x"))
                        .createdAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .finishedAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .finishedAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child ->
                        child.aggregated(Paging.first(1), GitLabDeploymentsAggregationResponseSelector::canceledRate)));
        values.add(selector.doraMetrics(
                GitLabAnalyticsDoraMetricsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .environmentTier(List.of("x"))
                        .environmentId(List.of("x"))
                        .environmentIdNot(List.of("x"))
                        .dateFrom(LocalDate.of(2024, 5, 1))
                        .dateTo(LocalDate.of(2024, 5, 1))
                        .build(),
                child -> child.aggregated(
                        Paging.first(1), GitLabDoraMetricsAggregationResponseSelector::changeFailureRate)));
        values.add(selector.duoCodeSuggestions(
                GitLabAnalyticsDuoCodeSuggestionsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .userId(List.of("x"))
                        .userIdNot(List.of("x"))
                        .language(List.of("x"))
                        .languageNot(List.of("x"))
                        .ideName(List.of("x"))
                        .ideNameNot(List.of("x"))
                        .timestampFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .timestampTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.aggregated(
                        Paging.first(1), GitLabDuoCodeSuggestionsAggregationResponseSelector::acceptanceRate)));
        values.add(selector.duoToolCalls(
                GitLabAnalyticsDuoToolCallsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .toolName(List.of("x"))
                        .toolNameNot(List.of("x"))
                        .event(List.of("x"))
                        .toolAccess(List.of("x"))
                        .toolAccessNot(List.of("x"))
                        .flowType(List.of("x"))
                        .flowTypeNot(List.of("x"))
                        .userId(List.of("x"))
                        .userIdNot(List.of("x"))
                        .groupId(List.of("x"))
                        .timestampFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .timestampTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.aggregated(
                        Paging.first(1), GitLabDuoToolCallsAggregationResponseSelector::readOnlySessionsCount)));
        values.add(selector.duoUsageEvents(
                GitLabAnalyticsDuoUsageEventsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .userId(List.of("x"))
                        .userIdNot(List.of("x"))
                        .groupId(List.of("x"))
                        .event(List.of("x"))
                        .eventNot(List.of("x"))
                        .feature(List.of("x"))
                        .featureNot(List.of("x"))
                        .flowType(List.of("x"))
                        .flowTypeNot(List.of("x"))
                        .timestampFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .timestampTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.aggregated(
                        Paging.first(1), GitLabDuoUsageEventsAggregationResponseSelector::featuresCount)));
        values.add(selector.duoWorkflows(
                GitLabAnalyticsDuoWorkflowsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .workflowDefinition(List.of("x"))
                        .workflowDefinitionNot(List.of("x"))
                        .status(List.of("x"))
                        .statusNot(List.of("x"))
                        .dropReason(List.of("x"))
                        .dropReasonNot(List.of("x"))
                        .sourceType(List.of("x"))
                        .sourceTypeNot(List.of("x"))
                        .projectId(List.of("x"))
                        .projectIdNot(List.of("x"))
                        .userId(List.of("x"))
                        .userIdNot(List.of("x"))
                        .modelUsed(List.of("x"))
                        .modelUsedNot(List.of("x"))
                        .groupId(List.of("x"))
                        .createdAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .flowTypesUsedFrom(1)
                        .flowTypesUsedTo(1)
                        .activeDaysFrom(1)
                        .activeDaysTo(1)
                        .build(),
                child -> child.aggregated(
                        Paging.first(1), GitLabDuoWorkflowsAggregationResponseSelector::churnedUsersCount)));
        values.add(selector.mergeRequests(
                GitLabAnalyticsMergeRequestsFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .targetBranch(List.of("x"))
                        .targetBranchNot(List.of("x"))
                        .stateId(List.of("x"))
                        .stateIdNot(List.of("x"))
                        .authorId(List.of("x"))
                        .authorIdNot(List.of("x"))
                        .createdByDuo(List.of(true))
                        .authorHuman(List.of(true))
                        .createdAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .createdAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .metricMergedAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .metricMergedAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.aggregated(
                        Paging.first(1), GitLabMergeRequestsAggregationResponseSelector::acceptanceRate)));
        values.add(selector.pipelines(
                GitLabAnalyticsPipelinesFilterBuilder.builder()
                        .descendantsScope(
                                GitLabAggregationScopeInputBuilder.builder().build())
                        .status(List.of("x"))
                        .statusNot(List.of("x"))
                        .source(List.of("x"))
                        .sourceNot(List.of("x"))
                        .ref(List.of("x"))
                        .refNot(List.of("x"))
                        .userId(List.of("x"))
                        .userIdNot(List.of("x"))
                        .startedAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .startedAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .finishedAtFrom(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .finishedAtTo(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                        .build(),
                child -> child.aggregated(
                        Paging.first(1), GitLabPipelinesAggregationResponseSelector::durationQuantile)));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAnalyticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPlatformCreditsSyncedAt());
        values.add(selector.agentPlatformSessions(child -> child.aggregated(
                Paging.first(1), GitLabAgentPlatformSessionsAggregationResponseSelector::completionRate)));
        values.add(selector.contributions(child ->
                child.aggregated(Paging.first(1), GitLabContributionsAggregationResponseSelector::totalCount)));
        values.add(selector.deployments(child ->
                child.aggregated(Paging.first(1), GitLabDeploymentsAggregationResponseSelector::canceledRate)));
        values.add(selector.doraMetrics(child ->
                child.aggregated(Paging.first(1), GitLabDoraMetricsAggregationResponseSelector::changeFailureRate)));
        values.add(selector.duoCodeSuggestions(child -> child.aggregated(
                Paging.first(1), GitLabDuoCodeSuggestionsAggregationResponseSelector::acceptanceRate)));
        values.add(selector.duoToolCalls(child -> child.aggregated(
                Paging.first(1), GitLabDuoToolCallsAggregationResponseSelector::readOnlySessionsCount)));
        values.add(selector.duoUsageEvents(child ->
                child.aggregated(Paging.first(1), GitLabDuoUsageEventsAggregationResponseSelector::featuresCount)));
        values.add(selector.duoWorkflows(child ->
                child.aggregated(Paging.first(1), GitLabDuoWorkflowsAggregationResponseSelector::churnedUsersCount)));
        values.add(selector.mergeRequests(child ->
                child.aggregated(Paging.first(1), GitLabMergeRequestsAggregationResponseSelector::acceptanceRate)));
        values.add(selector.pipelines(child ->
                child.aggregated(Paging.first(1), GitLabPipelinesAggregationResponseSelector::durationQuantile)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAnalyticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAnalyticsSelectorImpl::new, GitLabAnalyticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1.5), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAnalyticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAnalyticsSelectorImpl::new, GitLabAnalyticsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        new Connection<>(List.of(1.5), false, null));
    }
}
