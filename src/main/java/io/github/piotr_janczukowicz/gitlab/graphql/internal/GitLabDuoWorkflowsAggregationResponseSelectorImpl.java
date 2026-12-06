package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseTotalCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowsAggregationResponseSelectorImpl implements GitLabDuoWorkflowsAggregationResponseSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowsAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer churnedUsersCount() {
        return cursor.scalar("churnedUsersCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R closedMrCount(
            final Function<GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsSelector, R> selection) {
        return cursor.object(
                "closedMrCount",
                child -> selection.apply(
                        new GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdMrCount(
            final Function<GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsSelector, R> selection) {
        return cursor.object(
                "createdMrCount",
                child -> selection.apply(
                        new GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Double creditsPerMergedMrRatio() {
        return cursor.scalar("creditsPerMergedMrRatio", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creditsUsed(
            final Function<GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelector, R> selection) {
        return cursor.object(
                "creditsUsed",
                child -> selection.apply(
                        new GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabDuoWorkflowsAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(new GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer flowTypesCount() {
        return cursor.scalar("flowTypesCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer joinedUsersCount() {
        return cursor.scalar("joinedUsersCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergedMrCount(
            final Function<GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelector, R> selection) {
        return cursor.object(
                "mergedMrCount",
                child -> selection.apply(
                        new GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R openMrCount(
            final Function<GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsSelector, R> selection) {
        return cursor.object(
                "openMrCount",
                child -> selection.apply(
                        new GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer previousPeriodUsersCount() {
        return cursor.scalar("previousPeriodUsersCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer projectsCount() {
        return cursor.scalar("projectsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer returningUsersCount() {
        return cursor.scalar("returningUsersCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalCount(final GitLabDuoWorkflowsAggregationResponseTotalCountFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("totalCount", LeafType.INT, Argument.of("status", "[String!]", filter.status()));
    }

    @Override
    public @Nullable Integer totalCount() {
        return totalCount(GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Integer usersCount() {
        return cursor.scalar("usersCount", LeafType.INT);
    }
}
