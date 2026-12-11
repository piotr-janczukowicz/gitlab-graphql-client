package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationScopeInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsAgentPlatformCreditsSyncedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsAgentPlatformSessionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsAgentPlatformSessionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsContributionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsContributionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDeploymentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDoraMetricsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDoraMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoCodeSuggestionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoCodeSuggestionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoToolCallsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoToolCallsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoUsageEventsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoUsageEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoWorkflowsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsDuoWorkflowsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsMergeRequestsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsMergeRequestsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsPipelinesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsPipelinesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationScopeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAnalyticsSelectorImpl implements GitLabAnalyticsSelector {

    private static final String TYPE_AGGREGATION_SCOPE_INPUT = "AggregationScopeInput";
    private static final String TYPE_STRING_LIST = "[String]";
    private static final String TYPE_TIME = "Time";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String TYPE_INT = "Int";
    private static final String PARAM_FILTER = "filter";
    private static final String DESCENDANTS_SCOPE = "descendantsScope";
    private static final String USER_ID = "userId";
    private static final String USER_ID_NOT = "userIdNot";
    private static final String FLOW_TYPE = "flowType";
    private static final String FLOW_TYPE_NOT = "flowTypeNot";
    private static final String CREATED_AT_FROM = "createdAtFrom";
    private static final String CREATED_AT_TO = "createdAtTo";
    private static final String STATUS = "status";
    private static final String STATUS_NOT = "statusNot";
    private static final String TIMESTAMP_FROM = "timestampFrom";
    private static final String TIMESTAMP_TO = "timestampTo";
    private static final String GROUP_ID = "groupId";

    private final Cursor cursor;

    GitLabAnalyticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant agentPlatformCreditsSyncedAt(
            final GitLabAnalyticsAgentPlatformCreditsSyncedAtFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "agentPlatformCreditsSyncedAt",
                LeafType.INSTANT,
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable));
    }

    @Override
    public @Nullable Instant agentPlatformCreditsSyncedAt() {
        return agentPlatformCreditsSyncedAt(GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder.builder()
                .build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPlatformSessions(
            final GitLabAnalyticsAgentPlatformSessionsFilter filter,
            final Function<GitLabAgentPlatformSessionsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "agentPlatformSessions",
                child -> selection.apply(new GitLabAgentPlatformSessionsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of(USER_ID, TYPE_STRING_LIST, filter.userId()),
                Argument.of(USER_ID_NOT, TYPE_STRING_LIST, filter.userIdNot()),
                Argument.of(FLOW_TYPE, TYPE_STRING_LIST, filter.flowType()),
                Argument.of(FLOW_TYPE_NOT, TYPE_STRING_LIST, filter.flowTypeNot()),
                Argument.of("projectId", TYPE_STRING_LIST, filter.projectId()),
                Argument.of("projectIdNot", TYPE_STRING_LIST, filter.projectIdNot()),
                Argument.of("createdEventAtFrom", TYPE_TIME, filter.createdEventAtFrom()),
                Argument.of("createdEventAtTo", TYPE_TIME, filter.createdEventAtTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPlatformSessions(
            final Function<GitLabAgentPlatformSessionsAggregationScopeSelector, R> selection) {
        return agentPlatformSessions(
                GitLabAnalyticsAgentPlatformSessionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R contributions(
            final GitLabAnalyticsContributionsFilter filter,
            final Function<GitLabContributionsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "contributions",
                child -> selection.apply(new GitLabContributionsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of("authorId", TYPE_STRING_LIST, filter.authorId()),
                Argument.of("authorIdNot", TYPE_STRING_LIST, filter.authorIdNot()),
                Argument.of(CREATED_AT_FROM, TYPE_TIME, filter.createdAtFrom()),
                Argument.of(CREATED_AT_TO, TYPE_TIME, filter.createdAtTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R contributions(
            final Function<GitLabContributionsAggregationScopeSelector, R> selection) {
        return contributions(GitLabAnalyticsContributionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deployments(
            final GitLabAnalyticsDeploymentsFilter filter,
            final Function<GitLabDeploymentsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "deployments",
                child -> selection.apply(new GitLabDeploymentsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of(STATUS, TYPE_STRING_LIST, filter.status()),
                Argument.of(STATUS_NOT, TYPE_STRING_LIST, filter.statusNot()),
                Argument.of("environmentId", TYPE_STRING_LIST, filter.environmentId()),
                Argument.of("environmentIdNot", TYPE_STRING_LIST, filter.environmentIdNot()),
                Argument.of("ref", TYPE_STRING_LIST, filter.ref()),
                Argument.of("refNot", TYPE_STRING_LIST, filter.refNot()),
                Argument.of(USER_ID, TYPE_STRING_LIST, filter.userId()),
                Argument.of(USER_ID_NOT, TYPE_STRING_LIST, filter.userIdNot()),
                Argument.of(CREATED_AT_FROM, TYPE_TIME, filter.createdAtFrom()),
                Argument.of(CREATED_AT_TO, TYPE_TIME, filter.createdAtTo()),
                Argument.of("finishedAtFrom", TYPE_TIME, filter.finishedAtFrom()),
                Argument.of("finishedAtTo", TYPE_TIME, filter.finishedAtTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deployments(
            final Function<GitLabDeploymentsAggregationScopeSelector, R> selection) {
        return deployments(GitLabAnalyticsDeploymentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R doraMetrics(
            final GitLabAnalyticsDoraMetricsFilter filter,
            final Function<GitLabDoraMetricsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "doraMetrics",
                child -> selection.apply(new GitLabDoraMetricsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of("environmentTier", TYPE_STRING_NON_NULL_LIST, filter.environmentTier()),
                Argument.of("environmentId", TYPE_STRING_LIST, filter.environmentId()),
                Argument.of("environmentIdNot", TYPE_STRING_LIST, filter.environmentIdNot()),
                Argument.of("dateFrom", "Date", filter.dateFrom()),
                Argument.of("dateTo", "Date", filter.dateTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R doraMetrics(
            final Function<GitLabDoraMetricsAggregationScopeSelector, R> selection) {
        return doraMetrics(GitLabAnalyticsDoraMetricsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoCodeSuggestions(
            final GitLabAnalyticsDuoCodeSuggestionsFilter filter,
            final Function<GitLabDuoCodeSuggestionsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "duoCodeSuggestions",
                child -> selection.apply(new GitLabDuoCodeSuggestionsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of(USER_ID, TYPE_STRING_LIST, filter.userId()),
                Argument.of(USER_ID_NOT, TYPE_STRING_LIST, filter.userIdNot()),
                Argument.of("language", TYPE_STRING_LIST, filter.language()),
                Argument.of("languageNot", TYPE_STRING_LIST, filter.languageNot()),
                Argument.of("ideName", TYPE_STRING_LIST, filter.ideName()),
                Argument.of("ideNameNot", TYPE_STRING_LIST, filter.ideNameNot()),
                Argument.of(TIMESTAMP_FROM, TYPE_TIME, filter.timestampFrom()),
                Argument.of(TIMESTAMP_TO, TYPE_TIME, filter.timestampTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoCodeSuggestions(
            final Function<GitLabDuoCodeSuggestionsAggregationScopeSelector, R> selection) {
        return duoCodeSuggestions(
                GitLabAnalyticsDuoCodeSuggestionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoToolCalls(
            final GitLabAnalyticsDuoToolCallsFilter filter,
            final Function<GitLabDuoToolCallsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "duoToolCalls",
                child -> selection.apply(new GitLabDuoToolCallsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of("toolName", TYPE_STRING_LIST, filter.toolName()),
                Argument.of("toolNameNot", TYPE_STRING_LIST, filter.toolNameNot()),
                Argument.of("event", TYPE_STRING_LIST, filter.event()),
                Argument.of("toolAccess", TYPE_STRING_LIST, filter.toolAccess()),
                Argument.of("toolAccessNot", TYPE_STRING_LIST, filter.toolAccessNot()),
                Argument.of(FLOW_TYPE, TYPE_STRING_LIST, filter.flowType()),
                Argument.of(FLOW_TYPE_NOT, TYPE_STRING_LIST, filter.flowTypeNot()),
                Argument.of(USER_ID, TYPE_STRING_LIST, filter.userId()),
                Argument.of(USER_ID_NOT, TYPE_STRING_LIST, filter.userIdNot()),
                Argument.of(GROUP_ID, TYPE_STRING_NON_NULL_LIST, filter.groupId()),
                Argument.of(TIMESTAMP_FROM, TYPE_TIME, filter.timestampFrom()),
                Argument.of(TIMESTAMP_TO, TYPE_TIME, filter.timestampTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoToolCalls(
            final Function<GitLabDuoToolCallsAggregationScopeSelector, R> selection) {
        return duoToolCalls(GitLabAnalyticsDuoToolCallsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoUsageEvents(
            final GitLabAnalyticsDuoUsageEventsFilter filter,
            final Function<GitLabDuoUsageEventsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "duoUsageEvents",
                child -> selection.apply(new GitLabDuoUsageEventsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of(USER_ID, TYPE_STRING_LIST, filter.userId()),
                Argument.of(USER_ID_NOT, TYPE_STRING_LIST, filter.userIdNot()),
                Argument.of(GROUP_ID, TYPE_STRING_NON_NULL_LIST, filter.groupId()),
                Argument.of("event", TYPE_STRING_LIST, filter.event()),
                Argument.of("eventNot", TYPE_STRING_LIST, filter.eventNot()),
                Argument.of("feature", TYPE_STRING_LIST, filter.feature()),
                Argument.of("featureNot", TYPE_STRING_LIST, filter.featureNot()),
                Argument.of(FLOW_TYPE, TYPE_STRING_LIST, filter.flowType()),
                Argument.of(FLOW_TYPE_NOT, TYPE_STRING_LIST, filter.flowTypeNot()),
                Argument.of(TIMESTAMP_FROM, TYPE_TIME, filter.timestampFrom()),
                Argument.of(TIMESTAMP_TO, TYPE_TIME, filter.timestampTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoUsageEvents(
            final Function<GitLabDuoUsageEventsAggregationScopeSelector, R> selection) {
        return duoUsageEvents(
                GitLabAnalyticsDuoUsageEventsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoWorkflows(
            final GitLabAnalyticsDuoWorkflowsFilter filter,
            final Function<GitLabDuoWorkflowsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "duoWorkflows",
                child -> selection.apply(new GitLabDuoWorkflowsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of("workflowDefinition", TYPE_STRING_LIST, filter.workflowDefinition()),
                Argument.of("workflowDefinitionNot", TYPE_STRING_LIST, filter.workflowDefinitionNot()),
                Argument.of(STATUS, TYPE_STRING_LIST, filter.status()),
                Argument.of(STATUS_NOT, TYPE_STRING_LIST, filter.statusNot()),
                Argument.of("dropReason", TYPE_STRING_LIST, filter.dropReason()),
                Argument.of("dropReasonNot", TYPE_STRING_LIST, filter.dropReasonNot()),
                Argument.of("sourceType", TYPE_STRING_LIST, filter.sourceType()),
                Argument.of("sourceTypeNot", TYPE_STRING_LIST, filter.sourceTypeNot()),
                Argument.of("projectId", TYPE_STRING_LIST, filter.projectId()),
                Argument.of("projectIdNot", TYPE_STRING_LIST, filter.projectIdNot()),
                Argument.of(USER_ID, TYPE_STRING_LIST, filter.userId()),
                Argument.of(USER_ID_NOT, TYPE_STRING_LIST, filter.userIdNot()),
                Argument.of("modelUsed", TYPE_STRING_LIST, filter.modelUsed()),
                Argument.of("modelUsedNot", TYPE_STRING_LIST, filter.modelUsedNot()),
                Argument.of(GROUP_ID, TYPE_STRING_NON_NULL_LIST, filter.groupId()),
                Argument.of(CREATED_AT_FROM, TYPE_TIME, filter.createdAtFrom()),
                Argument.of(CREATED_AT_TO, TYPE_TIME, filter.createdAtTo()),
                Argument.of("flowTypesUsedFrom", TYPE_INT, filter.flowTypesUsedFrom()),
                Argument.of("flowTypesUsedTo", TYPE_INT, filter.flowTypesUsedTo()),
                Argument.of("activeDaysFrom", TYPE_INT, filter.activeDaysFrom()),
                Argument.of("activeDaysTo", TYPE_INT, filter.activeDaysTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoWorkflows(
            final Function<GitLabDuoWorkflowsAggregationScopeSelector, R> selection) {
        return duoWorkflows(GitLabAnalyticsDuoWorkflowsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequests(
            final GitLabAnalyticsMergeRequestsFilter filter,
            final Function<GitLabMergeRequestsAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "mergeRequests",
                child -> selection.apply(new GitLabMergeRequestsAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of("targetBranch", TYPE_STRING_LIST, filter.targetBranch()),
                Argument.of("targetBranchNot", TYPE_STRING_LIST, filter.targetBranchNot()),
                Argument.of("stateId", TYPE_STRING_LIST, filter.stateId()),
                Argument.of("stateIdNot", TYPE_STRING_LIST, filter.stateIdNot()),
                Argument.of("authorId", TYPE_STRING_LIST, filter.authorId()),
                Argument.of("authorIdNot", TYPE_STRING_LIST, filter.authorIdNot()),
                Argument.of("createdByDuo", "[Boolean]", filter.createdByDuo()),
                Argument.of("authorHuman", "[Boolean]", filter.authorHuman()),
                Argument.of(CREATED_AT_FROM, TYPE_TIME, filter.createdAtFrom()),
                Argument.of(CREATED_AT_TO, TYPE_TIME, filter.createdAtTo()),
                Argument.of("metricMergedAtFrom", TYPE_TIME, filter.metricMergedAtFrom()),
                Argument.of("metricMergedAtTo", TYPE_TIME, filter.metricMergedAtTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequests(
            final Function<GitLabMergeRequestsAggregationScopeSelector, R> selection) {
        return mergeRequests(GitLabAnalyticsMergeRequestsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipelines(
            final GitLabAnalyticsPipelinesFilter filter,
            final Function<GitLabPipelinesAggregationScopeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "pipelines",
                child -> selection.apply(new GitLabPipelinesAggregationScopeSelectorImpl(child)),
                Argument.of(
                        DESCENDANTS_SCOPE,
                        TYPE_AGGREGATION_SCOPE_INPUT,
                        filter.descendantsScope(),
                        GitLabAggregationScopeInput::toVariable),
                Argument.of(STATUS, TYPE_STRING_LIST, filter.status()),
                Argument.of(STATUS_NOT, TYPE_STRING_LIST, filter.statusNot()),
                Argument.of("source", TYPE_STRING_LIST, filter.source()),
                Argument.of("sourceNot", TYPE_STRING_LIST, filter.sourceNot()),
                Argument.of("ref", TYPE_STRING_LIST, filter.ref()),
                Argument.of("refNot", TYPE_STRING_LIST, filter.refNot()),
                Argument.of(USER_ID, TYPE_STRING_LIST, filter.userId()),
                Argument.of(USER_ID_NOT, TYPE_STRING_LIST, filter.userIdNot()),
                Argument.of("startedAtFrom", TYPE_TIME, filter.startedAtFrom()),
                Argument.of("startedAtTo", TYPE_TIME, filter.startedAtTo()),
                Argument.of("finishedAtFrom", TYPE_TIME, filter.finishedAtFrom()),
                Argument.of("finishedAtTo", TYPE_TIME, filter.finishedAtTo()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipelines(
            final Function<GitLabPipelinesAggregationScopeSelector, R> selection) {
        return pipelines(GitLabAnalyticsPipelinesFilterBuilder.builder().build(), selection);
    }
}
