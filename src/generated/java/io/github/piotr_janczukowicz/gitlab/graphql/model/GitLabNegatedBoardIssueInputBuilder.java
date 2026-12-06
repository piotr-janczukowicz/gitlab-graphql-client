package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNegatedBoardIssueInputBuilder {

    private List<String> labelName;
    private String authorUsername;
    private String myReactionEmoji;
    private List<String> iids;
    private String milestoneTitle;
    private List<String> assigneeUsername;
    private String releaseTag;
    private List<GitLabIssueType> types;
    private List<String> workItemTypeIds;
    private GitLabMilestoneWildcardId milestoneWildcardId;
    private String epicId;
    private String iterationTitle;
    private String weight;
    private List<String> iterationId;
    private List<String> authorUsernames;
    private GitLabNegatedIterationWildcardId iterationWildcardId;
    private GitLabHealthStatus healthStatusFilter;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabNegatedBoardIssueInputBuilder() {}

    public static GitLabNegatedBoardIssueInputBuilder builder() {
        return new GitLabNegatedBoardIssueInputBuilder();
    }

    public static GitLabNegatedBoardIssueInputBuilder builder(final GitLabNegatedBoardIssueInput from) {
        return new GitLabNegatedBoardIssueInputBuilder()
                .labelName(from.labelName())
                .authorUsername(from.authorUsername())
                .myReactionEmoji(from.myReactionEmoji())
                .iids(from.iids())
                .milestoneTitle(from.milestoneTitle())
                .assigneeUsername(from.assigneeUsername())
                .releaseTag(from.releaseTag())
                .types(from.types())
                .workItemTypeIds(from.workItemTypeIds())
                .milestoneWildcardId(from.milestoneWildcardId())
                .epicId(from.epicId())
                .iterationTitle(from.iterationTitle())
                .weight(from.weight())
                .iterationId(from.iterationId())
                .authorUsernames(from.authorUsernames())
                .iterationWildcardId(from.iterationWildcardId())
                .healthStatusFilter(from.healthStatusFilter())
                .customField(from.customField());
    }

    public GitLabNegatedBoardIssueInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder releaseTag(final String releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder authorUsernames(final List<String> authorUsernames) {
        this.authorUsernames = authorUsernames;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder iterationWildcardId(final GitLabNegatedIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder healthStatusFilter(final GitLabHealthStatus healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabNegatedBoardIssueInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabNegatedBoardIssueInput build() {
        return new GitLabNegatedBoardIssueInput(labelName, authorUsername, myReactionEmoji, iids, milestoneTitle, assigneeUsername, releaseTag, types, workItemTypeIds, milestoneWildcardId, epicId, iterationTitle, weight, iterationId, authorUsernames, iterationWildcardId, healthStatusFilter, customField);
    }
}
