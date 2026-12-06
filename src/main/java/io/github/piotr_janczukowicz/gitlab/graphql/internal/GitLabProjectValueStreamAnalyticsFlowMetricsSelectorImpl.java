package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedValueStreamAnalyticsIssuableFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImpl
        implements GitLabProjectValueStreamAnalyticsFlowMetricsSelector {

    private static final String TYPE_TIME_NON_NULL = "Time!";
    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_ID = "ID";
    private static final String TYPE_INT = "Int";
    private static final String TYPE_NEGATED_VALUE_STREAM_ANALYTICS_ISSUABLE_FILTER =
            "NegatedValueStreamAnalyticsIssuableFilterInput";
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

    private final Cursor cursor;

    GitLabProjectValueStreamAnalyticsFlowMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cycleTime(
            final Instant from,
            final Instant to,
            final GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilter filter,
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
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cycleTime(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return cycleTime(
                from,
                to,
                GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deploymentCount(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        requireNonNull(from, PARAM_FROM);
        requireNonNull(to, PARAM_TO);
        return cursor.object(
                "deploymentCount",
                child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)),
                Argument.of(PARAM_FROM, TYPE_TIME_NON_NULL, from),
                Argument.of(PARAM_TO, TYPE_TIME_NON_NULL, to));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueCount(
            final Instant from,
            final Instant to,
            final GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilter filter,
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
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueCount(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return issueCount(
                from,
                to,
                GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issuesCompletedCount(
            final Instant from,
            final Instant to,
            final GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter filter,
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
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issuesCompletedCount(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return issuesCompletedCount(
                from,
                to,
                GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R leadTime(
            final Instant from,
            final Instant to,
            final GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilter filter,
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
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R leadTime(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return leadTime(
                from,
                to,
                GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timeToMerge(
            final Instant from,
            final Instant to,
            final GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter filter,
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
                Argument.of(LABEL_NAMES, TYPE_STRING_NON_NULL_LIST, filter.labelNames()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timeToMerge(
            final Instant from,
            final Instant to,
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return timeToMerge(
                from,
                to,
                GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder.builder()
                        .build(),
                selection);
    }
}
