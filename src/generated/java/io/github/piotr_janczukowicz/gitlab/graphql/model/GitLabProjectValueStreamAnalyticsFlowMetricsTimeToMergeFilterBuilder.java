package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder {

    private List<String> assigneeUsernames;
    private String authorUsername;
    private String milestoneTitle;
    private List<String> labelNames;

    private GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder() {}

    public static GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder builder() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder();
    }

    public static GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder builder(final GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter from) {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder()
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .milestoneTitle(from.milestoneTitle())
                .labelNames(from.labelNames());
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter build() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsTimeToMergeFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames);
    }
}
