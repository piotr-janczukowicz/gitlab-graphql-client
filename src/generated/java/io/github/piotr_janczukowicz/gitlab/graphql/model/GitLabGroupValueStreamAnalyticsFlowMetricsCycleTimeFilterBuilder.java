package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder {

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

    private GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder() {}

    public static GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder builder() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder();
    }

    public static GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder builder(final GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilter from) {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder()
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

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilter build() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsCycleTimeFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not, projectIds);
    }
}
