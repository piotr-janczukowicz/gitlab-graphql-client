package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabValueStreamStageMetricsFilterBuilder {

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

    private GitLabValueStreamStageMetricsFilterBuilder() {}

    public static GitLabValueStreamStageMetricsFilterBuilder builder() {
        return new GitLabValueStreamStageMetricsFilterBuilder();
    }

    public static GitLabValueStreamStageMetricsFilterBuilder builder(final GitLabValueStreamStageMetricsFilter from) {
        return new GitLabValueStreamStageMetricsFilterBuilder()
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

    public GitLabValueStreamStageMetricsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder labelNames(final List<String> labelNames) {
        this.labelNames = labelNames;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder not(final GitLabNegatedValueStreamAnalyticsIssuableFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabValueStreamStageMetricsFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabValueStreamStageMetricsFilter build() {
        return new GitLabValueStreamStageMetricsFilter(assigneeUsernames, authorUsername, milestoneTitle, labelNames, epicId, iterationId, weight, myReactionEmoji, not, projectIds);
    }
}
