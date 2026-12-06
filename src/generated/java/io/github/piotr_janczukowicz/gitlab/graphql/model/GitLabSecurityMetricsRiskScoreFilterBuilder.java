package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityMetricsRiskScoreFilterBuilder {

    private Boolean hasResolution;

    private GitLabSecurityMetricsRiskScoreFilterBuilder() {}

    public static GitLabSecurityMetricsRiskScoreFilterBuilder builder() {
        return new GitLabSecurityMetricsRiskScoreFilterBuilder();
    }

    public static GitLabSecurityMetricsRiskScoreFilterBuilder builder(final GitLabSecurityMetricsRiskScoreFilter from) {
        return new GitLabSecurityMetricsRiskScoreFilterBuilder()
                .hasResolution(from.hasResolution());
    }

    public GitLabSecurityMetricsRiskScoreFilterBuilder hasResolution(final Boolean hasResolution) {
        this.hasResolution = hasResolution;
        return this;
    }

    public GitLabSecurityMetricsRiskScoreFilter build() {
        return new GitLabSecurityMetricsRiskScoreFilter(hasResolution);
    }
}
