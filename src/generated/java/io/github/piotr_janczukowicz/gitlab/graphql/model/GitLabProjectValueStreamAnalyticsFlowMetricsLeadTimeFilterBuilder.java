package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder {

    private List<String> assigneeUsernames;
    private String authorUsername;
    private String milestoneTitle;
    private List<String> labelNames;
    private String epicId;
    private String iterationId;
    private Integer weight;
    private String myReactionEmoji;
    private GitLabNegatedValueStreamAnalyticsIssuableFilterInput not;

    private GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder() {}

    public static GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder builder() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder();
    }

    public static GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder builder(final GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilter from) {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder()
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

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilter build() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsLeadTimeFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not);
    }
}
