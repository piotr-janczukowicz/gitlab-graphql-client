package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedValueStreamAnalyticsIssuableFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImpl
        implements GitLabGroupValueStreamAnalyticsFlowMetricsSelector {

    private static final String TYPE_TIME_NON_NULL = "Time!";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_ID = "ID";
    private static final String TYPE_INT = "Int";
    private static final String TYPE_NEGATED_VALUE_STREAM_ANALYTICS_ISSUABLE_FILTER =
            "NegatedValueStreamAnalyticsIssuableFilterInput";
    private static final String TYPE_ID_NON_NULL_LIST = "[ID!]";
    private static final String PARAM_FROM = "from";
    private static final String PARAM_TO = "to";
    private static final String PARAM_FILTER = "filter";
    private static final String ASSIGNEE_USERNAMES = "assigneeUsernames";
    private static final String AUTHOR_USERNAME = "authorUsername";
    private static final String MILESTONE_TITLE = "milestoneTitle";
    private static final String LABEL_NAMES = "labelNames";
    private static final String EPIC_ID = "epicId";
    private static final String ITERATION_ID = "iterationId";
    private static final String WEIGHT = "weight";
    private static final String MY_REACTION_EMOJI = "myReactionEmoji";
    private static final String NOT = "not";
    private static final String PROJECT_IDS = "projectIds";

    private final Cursor cursor;

    GitLabGroupValueStreamAnalyticsFlowMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cycleTime(
            final Instant from,
            final Instant to,
            final GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilter filter,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        requireNonNull(from, PARAM_FROM);
        requireNonNull(to, PARAM_TO);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "cycleTime",
                child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)),
                Argument.of(PARAM_FROM, TYPE_TIME_NON_NULL, from),
                Argument.of(PARAM_TO, TYPE_TIME_NON_NULL, to),
                Argument.of(ASSIGNEE_USERNAMES, TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(AUTHOR_USERNAME, TYPE_STRING, filter.authorUsername()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(LABEL_NAMES, TYPE_STRING_NON_NULL_LIST, filter.labelNames()),
                Argument.of(EPIC_ID, TYPE_ID, filter.epicId()),
                Argument.of(ITERATION_ID, TYPE_ID, filter.iterationId()),
                Argument.of(WEIGHT, TYPE_INT, filter.weight()),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        NOT,
                        TYPE_NEGATED_VALUE_STREAM_ANALYTICS_ISSUABLE_FILTER,
                        filter.not(),
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable),
                Argument.of(PROJECT_IDS, TYPE_ID_NON_NULL_LIST, filter.projectIds()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cycleTime(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return cycleTime(
                from,
                to,
                GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deploymentCount(
            final Instant from,
            final Instant to,
            final GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilter filter,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        requireNonNull(from, PARAM_FROM);
        requireNonNull(to, PARAM_TO);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "deploymentCount",
                child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)),
                Argument.of(PARAM_FROM, TYPE_TIME_NON_NULL, from),
                Argument.of(PARAM_TO, TYPE_TIME_NON_NULL, to),
                Argument.of(PROJECT_IDS, TYPE_ID_NON_NULL_LIST, filter.projectIds()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deploymentCount(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return deploymentCount(
                from,
                to,
                GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueCount(
            final Instant from,
            final Instant to,
            final GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilter filter,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        requireNonNull(from, PARAM_FROM);
        requireNonNull(to, PARAM_TO);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "issueCount",
                child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)),
                Argument.of(PARAM_FROM, TYPE_TIME_NON_NULL, from),
                Argument.of(PARAM_TO, TYPE_TIME_NON_NULL, to),
                Argument.of(ASSIGNEE_USERNAMES, TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(AUTHOR_USERNAME, TYPE_STRING, filter.authorUsername()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(LABEL_NAMES, TYPE_STRING_NON_NULL_LIST, filter.labelNames()),
                Argument.of(EPIC_ID, TYPE_ID, filter.epicId()),
                Argument.of(ITERATION_ID, TYPE_ID, filter.iterationId()),
                Argument.of(WEIGHT, TYPE_INT, filter.weight()),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        NOT,
                        TYPE_NEGATED_VALUE_STREAM_ANALYTICS_ISSUABLE_FILTER,
                        filter.not(),
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable),
                Argument.of(PROJECT_IDS, TYPE_ID_NON_NULL_LIST, filter.projectIds()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueCount(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return issueCount(
                from,
                to,
                GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issuesCompletedCount(
            final Instant from,
            final Instant to,
            final GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter filter,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        requireNonNull(from, PARAM_FROM);
        requireNonNull(to, PARAM_TO);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "issuesCompletedCount",
                child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)),
                Argument.of(PARAM_FROM, TYPE_TIME_NON_NULL, from),
                Argument.of(PARAM_TO, TYPE_TIME_NON_NULL, to),
                Argument.of(ASSIGNEE_USERNAMES, TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(AUTHOR_USERNAME, TYPE_STRING, filter.authorUsername()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(LABEL_NAMES, TYPE_STRING_NON_NULL_LIST, filter.labelNames()),
                Argument.of(EPIC_ID, TYPE_ID, filter.epicId()),
                Argument.of(ITERATION_ID, TYPE_ID, filter.iterationId()),
                Argument.of(WEIGHT, TYPE_INT, filter.weight()),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        NOT,
                        TYPE_NEGATED_VALUE_STREAM_ANALYTICS_ISSUABLE_FILTER,
                        filter.not(),
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable),
                Argument.of(PROJECT_IDS, TYPE_ID_NON_NULL_LIST, filter.projectIds()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issuesCompletedCount(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return issuesCompletedCount(
                from,
                to,
                GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R leadTime(
            final Instant from,
            final Instant to,
            final GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilter filter,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        requireNonNull(from, PARAM_FROM);
        requireNonNull(to, PARAM_TO);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "leadTime",
                child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)),
                Argument.of(PARAM_FROM, TYPE_TIME_NON_NULL, from),
                Argument.of(PARAM_TO, TYPE_TIME_NON_NULL, to),
                Argument.of(ASSIGNEE_USERNAMES, TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(AUTHOR_USERNAME, TYPE_STRING, filter.authorUsername()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(LABEL_NAMES, TYPE_STRING_NON_NULL_LIST, filter.labelNames()),
                Argument.of(EPIC_ID, TYPE_ID, filter.epicId()),
                Argument.of(ITERATION_ID, TYPE_ID, filter.iterationId()),
                Argument.of(WEIGHT, TYPE_INT, filter.weight()),
                Argument.of(MY_REACTION_EMOJI, TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        NOT,
                        TYPE_NEGATED_VALUE_STREAM_ANALYTICS_ISSUABLE_FILTER,
                        filter.not(),
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable),
                Argument.of(PROJECT_IDS, TYPE_ID_NON_NULL_LIST, filter.projectIds()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R leadTime(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return leadTime(
                from,
                to,
                GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timeToMerge(
            final Instant from,
            final Instant to,
            final GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter filter,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        requireNonNull(from, PARAM_FROM);
        requireNonNull(to, PARAM_TO);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "timeToMerge",
                child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)),
                Argument.of(PARAM_FROM, TYPE_TIME_NON_NULL, from),
                Argument.of(PARAM_TO, TYPE_TIME_NON_NULL, to),
                Argument.of(ASSIGNEE_USERNAMES, TYPE_STRING_NON_NULL_LIST, filter.assigneeUsernames()),
                Argument.of(AUTHOR_USERNAME, TYPE_STRING, filter.authorUsername()),
                Argument.of(MILESTONE_TITLE, TYPE_STRING, filter.milestoneTitle()),
                Argument.of(LABEL_NAMES, TYPE_STRING_NON_NULL_LIST, filter.labelNames()),
                Argument.of(PROJECT_IDS, TYPE_ID_NON_NULL_LIST, filter.projectIds()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timeToMerge(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return timeToMerge(
                from,
                to,
                GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder.builder()
                        .build(),
                selection);
    }
}
