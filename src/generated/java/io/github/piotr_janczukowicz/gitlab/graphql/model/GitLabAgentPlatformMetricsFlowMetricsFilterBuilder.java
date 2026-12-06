package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAgentPlatformMetricsFlowMetricsFilterBuilder {

    private GitLabFlowTypeSort sort;

    private GitLabAgentPlatformMetricsFlowMetricsFilterBuilder() {}

    public static GitLabAgentPlatformMetricsFlowMetricsFilterBuilder builder() {
        return new GitLabAgentPlatformMetricsFlowMetricsFilterBuilder();
    }

    public static GitLabAgentPlatformMetricsFlowMetricsFilterBuilder builder(final GitLabAgentPlatformMetricsFlowMetricsFilter from) {
        return new GitLabAgentPlatformMetricsFlowMetricsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabAgentPlatformMetricsFlowMetricsFilterBuilder sort(final GitLabFlowTypeSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAgentPlatformMetricsFlowMetricsFilter build() {
        return new GitLabAgentPlatformMetricsFlowMetricsFilter(sort);
    }
}
