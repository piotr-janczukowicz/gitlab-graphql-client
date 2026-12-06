package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBoardIssueInputBuilder {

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
    private GitLabNegatedBoardIssueInput not;
    private GitLabUnionedIssueFilterInput or;
    private String search;
    private GitLabAssigneeWildcardId assigneeWildcardId;
    private Boolean confidential;
    private GitLabEpicWildcardId epicWildcardId;
    private Boolean includeSubepics;
    private GitLabIterationWildcardId iterationWildcardId;
    private List<String> iterationCadenceId;
    private GitLabWeightWildcardId weightWildcardId;
    private GitLabHealthStatusFilter healthStatusFilter;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;
    private GitLabWorkItemWidgetStatusFilterInput status;

    private GitLabBoardIssueInputBuilder() {}

    public static GitLabBoardIssueInputBuilder builder() {
        return new GitLabBoardIssueInputBuilder();
    }

    public static GitLabBoardIssueInputBuilder builder(final GitLabBoardIssueInput from) {
        return new GitLabBoardIssueInputBuilder()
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
                .not(from.not())
                .or(from.or())
                .search(from.search())
                .assigneeWildcardId(from.assigneeWildcardId())
                .confidential(from.confidential())
                .epicWildcardId(from.epicWildcardId())
                .includeSubepics(from.includeSubepics())
                .iterationWildcardId(from.iterationWildcardId())
                .iterationCadenceId(from.iterationCadenceId())
                .weightWildcardId(from.weightWildcardId())
                .healthStatusFilter(from.healthStatusFilter())
                .customField(from.customField())
                .status(from.status());
    }

    public GitLabBoardIssueInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabBoardIssueInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabBoardIssueInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabBoardIssueInputBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabBoardIssueInputBuilder milestoneTitle(final String milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabBoardIssueInputBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabBoardIssueInputBuilder releaseTag(final String releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabBoardIssueInputBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabBoardIssueInputBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabBoardIssueInputBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabBoardIssueInputBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabBoardIssueInputBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabBoardIssueInputBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabBoardIssueInputBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabBoardIssueInputBuilder not(final GitLabNegatedBoardIssueInput not) {
        this.not = not;
        return this;
    }

    public GitLabBoardIssueInputBuilder or(final GitLabUnionedIssueFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabBoardIssueInputBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabBoardIssueInputBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabBoardIssueInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabBoardIssueInputBuilder epicWildcardId(final GitLabEpicWildcardId epicWildcardId) {
        this.epicWildcardId = epicWildcardId;
        return this;
    }

    public GitLabBoardIssueInputBuilder includeSubepics(final Boolean includeSubepics) {
        this.includeSubepics = includeSubepics;
        return this;
    }

    public GitLabBoardIssueInputBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabBoardIssueInputBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabBoardIssueInputBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabBoardIssueInputBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabBoardIssueInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabBoardIssueInputBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabBoardIssueInput build() {
        return new GitLabBoardIssueInput(labelName, authorUsername, myReactionEmoji, iids, milestoneTitle, assigneeUsername, releaseTag, types, workItemTypeIds, milestoneWildcardId, epicId, iterationTitle, weight, iterationId, not, or, search, assigneeWildcardId, confidential, epicWildcardId, includeSubepics, iterationWildcardId, iterationCadenceId, weightWildcardId, healthStatusFilter, customField, status);
    }
}
