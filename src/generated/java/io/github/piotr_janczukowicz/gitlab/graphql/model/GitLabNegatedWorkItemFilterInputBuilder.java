package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNegatedWorkItemFilterInputBuilder {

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

    private GitLabNegatedWorkItemFilterInputBuilder() {}

    public static GitLabNegatedWorkItemFilterInputBuilder builder() {
        return new GitLabNegatedWorkItemFilterInputBuilder();
    }

    public static GitLabNegatedWorkItemFilterInputBuilder builder(final GitLabNegatedWorkItemFilterInput from) {
        return new GitLabNegatedWorkItemFilterInputBuilder()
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

    public GitLabNegatedWorkItemFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder authorUsername(final List<String> authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder milestoneWildcardId(final GitLabNegatedMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder healthStatusFilter(final List<GitLabHealthStatus> healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabNegatedWorkItemFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabNegatedWorkItemFilterInput build() {
        return new GitLabNegatedWorkItemFilterInput(assigneeUsernames, authorUsername, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, parentIds, releaseTag, types, workItemTypeIds, healthStatusFilter, weight, iterationId, iterationWildcardId, customField);
    }
}
