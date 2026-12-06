package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDurationMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDeploymentsAggregationResponseSelectorImpl implements GitLabDeploymentsAggregationResponseSelector {

    private final Cursor cursor;

    GitLabDeploymentsAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double canceledRate() {
        return cursor.scalar("canceledRate", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double deploymentDurationQuantile(
            final GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "deploymentDurationQuantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double deploymentDurationQuantile() {
        return deploymentDurationQuantile(
                GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder.builder()
                        .build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabDeploymentsAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(new GitLabDeploymentsAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duration(
            final Function<GitLabDeploymentsAggregationResponseDurationMetricsSelector, R> selection) {
        return cursor.object(
                "duration",
                child -> selection.apply(new GitLabDeploymentsAggregationResponseDurationMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Double failureRate() {
        return cursor.scalar("failureRate", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double successRate() {
        return cursor.scalar("successRate", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer totalCount() {
        return cursor.scalar("totalCount", LeafType.INT);
    }
}
