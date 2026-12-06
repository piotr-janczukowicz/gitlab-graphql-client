package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelectorImpl
        implements GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelector {

    private final Cursor cursor;

    GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer max() {
        return cursor.scalar("max", LeafType.INT);
    }

    @Override
    public @Nullable Double mean() {
        return cursor.scalar("mean", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer min() {
        return cursor.scalar("min", LeafType.INT);
    }

    @Override
    public @Nullable Double quantile(
            final GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("quantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double quantile() {
        return quantile(GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsQuantileFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Double sum() {
        return cursor.scalar("sum", LeafType.FLOAT);
    }
}
