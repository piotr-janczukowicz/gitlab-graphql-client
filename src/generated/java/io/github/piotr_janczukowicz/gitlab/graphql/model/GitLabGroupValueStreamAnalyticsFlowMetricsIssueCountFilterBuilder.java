package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder {

    private List<String> assigneeUsernames;
    private String authorUsername;
    private String milestoneTitle;
    private List<String> labelNames;
    private String epicId;
    private String iterationId;
    private Integer weight;
    private String myReactionEmoji;
    private GitLabNegatedValueStreamAnalyticsIssuableFilterInput not;
    private List<String> projectIds;

    private GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder() {}

    public static GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder builder() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder();
    }

    public static GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder builder(final GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilter from) {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder()
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .milestoneTitle(from.milestoneTitle())
                .labelNames(from.labelNames())
                .epicId(from.epicId())
                .iterationId(from.iterationId())
                .weight(from.weight())
                .myReactionEmoji(from.myReactionEmoji())
                .not(from.not())
                .projectIds(from.projectIds());
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilter build() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsIssueCountFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not, projectIds);
    }
}
