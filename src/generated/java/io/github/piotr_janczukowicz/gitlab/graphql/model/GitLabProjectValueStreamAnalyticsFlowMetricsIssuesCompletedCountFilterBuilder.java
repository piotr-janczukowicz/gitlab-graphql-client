package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder {

    private List<String> assigneeUsernames;
    private String authorUsername;
    private String milestoneTitle;
    private List<String> labelNames;
    private String epicId;
    private String iterationId;
    private Integer weight;
    private String myReactionEmoji;
    private GitLabNegatedValueStreamAnalyticsIssuableFilterInput not;

    private GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder() {}

    public static GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder builder() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder();
    }

    public static GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder builder(final GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter from) {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder()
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

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter build() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsIssuesCompletedCountFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not);
    }
}
