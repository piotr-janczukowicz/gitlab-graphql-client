package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder {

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

    private GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder() {}

    public static GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder builder() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder();
    }

    public static GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder builder(final GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter from) {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder()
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

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter build() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not, projectIds);
    }
}
