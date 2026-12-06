package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNegatedIssueFilterInputBuilder {

    private String assigneeId;
    private List<String> assigneeUsernames;
    private List<String> authorUsername;
    private List<String> iids;
    private List<String> labelName;
    private List<String> milestoneTitle;
    private GitLabNegatedMilestoneWildcardId milestoneWildcardId;
    private String myReactionEmoji;
    private List<String> releaseTag;
    private List<GitLabIssueType> types;
    private String epicId;
    private String weight;
    private List<String> iterationId;
    private GitLabIterationWildcardId iterationWildcardId;
    private List<GitLabHealthStatus> healthStatusFilter;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;

    private GitLabNegatedIssueFilterInputBuilder() {}

    public static GitLabNegatedIssueFilterInputBuilder builder() {
        return new GitLabNegatedIssueFilterInputBuilder();
    }

    public static GitLabNegatedIssueFilterInputBuilder builder(final GitLabNegatedIssueFilterInput from) {
        return new GitLabNegatedIssueFilterInputBuilder()
                .assigneeId(from.assigneeId())
                .assigneeUsernames(from.assigneeUsernames())
                .authorUsername(from.authorUsername())
                .iids(from.iids())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .milestoneWildcardId(from.milestoneWildcardId())
                .myReactionEmoji(from.myReactionEmoji())
                .releaseTag(from.releaseTag())
                .types(from.types())
                .epicId(from.epicId())
                .weight(from.weight())
                .iterationId(from.iterationId())
                .iterationWildcardId(from.iterationWildcardId())
                .healthStatusFilter(from.healthStatusFilter())
                .customField(from.customField());
    }

    public GitLabNegatedIssueFilterInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder authorUsername(final List<String> authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder milestoneWildcardId(final GitLabNegatedMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder healthStatusFilter(final List<GitLabHealthStatus> healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabNegatedIssueFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabNegatedIssueFilterInput build() {
        return new GitLabNegatedIssueFilterInput(assigneeId, assigneeUsernames, authorUsername, iids, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, releaseTag, types, epicId, weight, iterationId, iterationWildcardId, healthStatusFilter, customField);
    }
}
