package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder {

    private List<String> assigneeUsernames;
    private String authorUsername;
    private String milestoneTitle;
    private List<String> labelNames;
    private String epicId;
    private String iterationId;
    private Integer weight;
    private String myReactionEmoji;
    private GitLabNegatedValueStreamAnalyticsIssuableFilterInput not;

    private GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder() {}

    public static GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder builder() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder();
    }

    public static GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder builder(final GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilter from) {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder()
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .milestoneTitle(from.milestoneTitle())
                .labelNames(from.labelNames())
                .epicId(from.epicId())
                .iterationId(from.iterationId())
                .weight(from.weight())
                .myReactionEmoji(from.myReactionEmoji())
                .not(from.not());
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilter build() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsIssueCountFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not);
    }
}
