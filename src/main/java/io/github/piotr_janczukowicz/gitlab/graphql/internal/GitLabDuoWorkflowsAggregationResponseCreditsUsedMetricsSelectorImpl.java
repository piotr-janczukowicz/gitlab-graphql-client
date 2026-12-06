package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelectorImpl
        implements GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double max() {
        return cursor.scalar("max", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double mean() {
        return cursor.scalar("mean", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double min() {
        return cursor.scalar("min", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double quantile(
            final GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("quantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double quantile() {
        return quantile(GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Double sum() {
        return cursor.scalar("sum", LeafType.FLOAT);
    }
}
