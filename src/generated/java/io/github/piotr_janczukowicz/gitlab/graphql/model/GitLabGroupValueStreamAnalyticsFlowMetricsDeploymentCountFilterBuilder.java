package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder {

    private List<String> projectIds;

    private GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder() {}

    public static GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder builder() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder();
    }

    public static GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder builder(final GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilter from) {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder()
                .projectIds(from.projectIds());
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilter build() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsDeploymentCountFilter(projectIds);
    }
}
