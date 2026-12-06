package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder {

    private List<String> assigneeUsernames;
    private String authorUsername;
    private String milestoneTitle;
    private List<String> labelNames;
    private String epicId;
    private String iterationId;
    private Integer weight;
    private String myReactionEmoji;
    private GitLabNegatedValueStreamAnalyticsIssuableFilterInput not;

    private GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder() {}

    public static GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder builder() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder();
    }

    public static GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder builder(final GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilter from) {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder()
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

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilter build() {
        return new GitLabProjectValueStreamAnalyticsFlowMetricsCycleTimeFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not);
    }
}
