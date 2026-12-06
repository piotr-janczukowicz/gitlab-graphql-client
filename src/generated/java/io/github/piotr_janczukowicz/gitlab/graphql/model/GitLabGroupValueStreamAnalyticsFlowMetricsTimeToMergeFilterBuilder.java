package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder {

    private List<String> assigneeUsernames;
    private String authorUsername;
    private String milestoneTitle;
    private List<String> labelNames;
    private List<String> projectIds;

    private GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder() {}

    public static GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder builder() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder();
    }

    public static GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder builder(final GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter from) {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder()
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .milestoneTitle(from.milestoneTitle())
                .labelNames(from.labelNames())
                .projectIds(from.projectIds());
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter build() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsTimeToMergeFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, projectIds);
    }
}
