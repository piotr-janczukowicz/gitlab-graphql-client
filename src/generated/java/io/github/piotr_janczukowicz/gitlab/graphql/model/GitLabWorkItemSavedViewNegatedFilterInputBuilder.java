package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemSavedViewNegatedFilterInputBuilder {

    private List<String> assigneeUsernames;
    private List<String> authorUsername;
    private List<String> labelName;
    private List<String> milestoneTitle;
    private GitLabNegatedMilestoneWildcardId milestoneWildcardId;
    private String myReactionEmoji;
    private List<String> parentIds;
    private List<String> releaseTag;
    private List<GitLabIssueType> types;
    private List<String> workItemTypeIds;
    private List<GitLabHealthStatus> healthStatusFilter;
    private String weight;
    private List<String> iterationId;
    private GitLabIterationWildcardId iterationWildcardId;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabWorkItemSavedViewNegatedFilterInputBuilder() {}

    public static GitLabWorkItemSavedViewNegatedFilterInputBuilder builder() {
        return new GitLabWorkItemSavedViewNegatedFilterInputBuilder();
    }

    public static GitLabWorkItemSavedViewNegatedFilterInputBuilder builder(final GitLabWorkItemSavedViewNegatedFilterInput from) {
        return new GitLabWorkItemSavedViewNegatedFilterInputBuilder()
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .milestoneWildcardId(from.milestoneWildcardId())
                .myReactionEmoji(from.myReactionEmoji())
                .parentIds(from.parentIds())
                .releaseTag(from.releaseTag())
                .types(from.types())
                .workItemTypeIds(from.workItemTypeIds())
                .healthStatusFilter(from.healthStatusFilter())
                .weight(from.weight())
                .iterationId(from.iterationId())
                .iterationWildcardId(from.iterationWildcardId())
                .customField(from.customField());
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder authorUsername(final List<String> authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder milestoneWildcardId(final GitLabNegatedMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder healthStatusFilter(final List<GitLabHealthStatus> healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabWorkItemSavedViewNegatedFilterInput build() {
        return new GitLabWorkItemSavedViewNegatedFilterInput(assigneeUsernames, authorUsername, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, parentIds, releaseTag, types, workItemTypeIds, healthStatusFilter, weight, iterationId, iterationWildcardId, customField);
    }
}
