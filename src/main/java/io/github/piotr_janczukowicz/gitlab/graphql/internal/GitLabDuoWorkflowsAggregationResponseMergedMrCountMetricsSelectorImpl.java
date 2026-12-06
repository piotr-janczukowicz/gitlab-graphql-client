package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelectorImpl
        implements GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelectorImpl(final Cursor cursor) {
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
            final GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("quantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double quantile() {
        return quantile(GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsQuantileFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Double sum() {
        return cursor.scalar("sum", LeafType.FLOAT);
    }
}
