package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder {

    private Double quantile;

    private GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder() {}

    public static GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder builder() {
        return new GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder();
    }

    public static GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder builder(final GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilter from) {
        return new GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder()
                .quantile(from.quantile());
    }

    public GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder quantile(final Double quantile) {
        this.quantile = quantile;
        return this;
    }

    public GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilter build() {
        return new GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilter(quantile);
    }
}
