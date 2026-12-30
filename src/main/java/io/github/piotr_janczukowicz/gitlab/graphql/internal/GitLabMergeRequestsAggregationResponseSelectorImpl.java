package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestsAggregationResponseSelectorImpl
        implements GitLabMergeRequestsAggregationResponseSelector {

    private final Cursor cursor;

    GitLabMergeRequestsAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double acceptanceRate() {
        return cursor.scalar("acceptanceRate", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer authorsCount() {
        return cursor.scalar("authorsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeReviewTime(
            final Function<GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsSelector, R> selection) {
        return cursor.object(
                "codeReviewTime",
                child -> selection.apply(
                        new GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabMergeRequestsAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(new GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public @Nullable Double mergedPerAuthorRatio() {
        return cursor.scalar("mergedPerAuthorRatio", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer throughputCount() {
        return cursor.scalar("throughputCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timeToFirstReview(
            final Function<GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelector, R> selection) {
        return cursor.object(
                "timeToFirstReview",
                child -> selection.apply(
                        new GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timeToMerge(
            final Function<GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelector, R> selection) {
        return cursor.object(
                "timeToMerge",
                child -> selection.apply(
                        new GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Double timeToMergeQuantile(
            final GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "timeToMergeQuantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double timeToMergeQuantile() {
        return timeToMergeQuantile(GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Integer totalCount() {
        return cursor.scalar("totalCount", LeafType.INT);
    }
}
