package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDeploymentsAggregationResponseSelector {

    @Nullable Double canceledRate();

    @Nullable Double deploymentDurationQuantile(GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilter filter);

    @Nullable Double deploymentDurationQuantile();

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabDeploymentsAggregationResponseDimensionsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duration(
            Function<GitLabDeploymentsAggregationResponseDurationMetricsSelector, R> selection);

    @Nullable Double failureRate();

    @Nullable Double successRate();

    @Nullable Integer totalCount();
}
