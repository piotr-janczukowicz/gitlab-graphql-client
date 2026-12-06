package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder {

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

    private GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder() {}

    public static GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder builder() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder();
    }

    public static GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder builder(final GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilter from) {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder()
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

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilter build() {
        return new GitLabGroupValueStreamAnalyticsFlowMetricsLeadTimeFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not, projectIds);
    }
}
