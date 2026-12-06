package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectIssueStatusCountsFilterBuilder {

    private String search;
    private List<GitLabIssuableSearchableField> in;
    private String assigneeId;
    private String assigneeUsername;
    private List<String> assigneeUsernames;
    private GitLabAssigneeWildcardId assigneeWildcardId;
    private String authorUsername;
    private Instant closedAfter;
    private Instant closedBefore;
    private Boolean confidential;
    private Instant createdAfter;
    private Instant createdBefore;
    private String crmContactId;
    private String crmOrganizationId;
    private Instant dueAfter;
    private Instant dueBefore;
    private String iid;
    private List<String> iids;
    private List<String> labelName;
    private List<String> milestoneTitle;
    private GitLabMilestoneWildcardId milestoneWildcardId;
    private String myReactionEmoji;
    private GitLabNegatedIssueFilterInput not;
    private GitLabUnionedIssueFilterInput or;
    private GitLabSubscriptionStatus subscribed;
    private List<GitLabIssueType> types;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private List<String> workItemTypeIds;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;
    private String epicId;
    private GitLabEpicWildcardId epicWildcardId;
    private Boolean includeSubepics;
    private List<String> iterationId;
    private String iterationTitle;
    private GitLabIterationWildcardId iterationWildcardId;
    private List<String> iterationCadenceId;
    private String weight;
    private GitLabWeightWildcardId weightWildcardId;
    private GitLabHealthStatusFilter healthStatusFilter;
    private GitLabWorkItemWidgetStatusFilterInput status;
    private List<String> releaseTag;
    private GitLabReleaseTagWildcardId releaseTagWildcardId;

    private GitLabProjectIssueStatusCountsFilterBuilder() {}

    public static GitLabProjectIssueStatusCountsFilterBuilder builder() {
        return new GitLabProjectIssueStatusCountsFilterBuilder();
    }

    public static GitLabProjectIssueStatusCountsFilterBuilder builder(final GitLabProjectIssueStatusCountsFilter from) {
        return new GitLabProjectIssueStatusCountsFilterBuilder()
                .search(from.search())
                .in(from.in())
                .assigneeId(from.assigneeId())
                .assigneeUsername(from.assigneeUsername())
                .assigneeUsernames(from.assigneeUsernames())
                .assigneeWildcardId(from.assigneeWildcardId())
                .authorUsername(from.authorUsername())
                .closedAfter(from.closedAfter())
                .closedBefore(from.closedBefore())
                .confidential(from.confidential())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .crmContactId(from.crmContactId())
                .crmOrganizationId(from.crmOrganizationId())
                .dueAfter(from.dueAfter())
                .dueBefore(from.dueBefore())
                .iid(from.iid())
                .iids(from.iids())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .milestoneWildcardId(from.milestoneWildcardId())
                .myReactionEmoji(from.myReactionEmoji())
                .not(from.not())
                .or(from.or())
                .subscribed(from.subscribed())
                .types(from.types())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .workItemTypeIds(from.workItemTypeIds())
                .customField(from.customField())
                .epicId(from.epicId())
                .epicWildcardId(from.epicWildcardId())
                .includeSubepics(from.includeSubepics())
                .iterationId(from.iterationId())
                .iterationTitle(from.iterationTitle())
                .iterationWildcardId(from.iterationWildcardId())
                .iterationCadenceId(from.iterationCadenceId())
                .weight(from.weight())
                .weightWildcardId(from.weightWildcardId())
                .healthStatusFilter(from.healthStatusFilter())
                .status(from.status())
                .releaseTag(from.releaseTag())
                .releaseTagWildcardId(from.releaseTagWildcardId());
    }

    public GitLabProjectIssueStatusCountsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder not(final GitLabNegatedIssueFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder or(final GitLabUnionedIssueFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder epicWildcardId(final GitLabEpicWildcardId epicWildcardId) {
        this.epicWildcardId = epicWildcardId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder includeSubepics(final Boolean includeSubepics) {
        this.includeSubepics = includeSubepics;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilterBuilder releaseTagWildcardId(final GitLabReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabProjectIssueStatusCountsFilter build() {
        return new GitLabProjectIssueStatusCountsFilter(search, in, assigneeId, assigneeUsername, assigneeUsernames, assigneeWildcardId, authorUsername, closedAfter, closedBefore, confidential, createdAfter, createdBefore, crmContactId, crmOrganizationId, dueAfter, dueBefore, iid, iids, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, not, or, subscribed, types, updatedAfter, updatedBefore, workItemTypeIds, customField, epicId, epicWildcardId, includeSubepics, iterationId, iterationTitle, iterationWildcardId, iterationCadenceId, weight, weightWildcardId, healthStatusFilter, status, releaseTag, releaseTagWildcardId);
    }
}
