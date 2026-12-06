package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectIssueFilterBuilder {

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
    private GitLabIssueSort sort;
    private GitLabIssuableState state;
    private GitLabHealthStatus healthStatus;
    private List<String> releaseTag;
    private GitLabReleaseTagWildcardId releaseTagWildcardId;

    private GitLabProjectIssueFilterBuilder() {}

    public static GitLabProjectIssueFilterBuilder builder() {
        return new GitLabProjectIssueFilterBuilder();
    }

    public static GitLabProjectIssueFilterBuilder builder(final GitLabProjectIssueFilter from) {
        return new GitLabProjectIssueFilterBuilder()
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
                .sort(from.sort())
                .state(from.state())
                .healthStatus(from.healthStatus())
                .releaseTag(from.releaseTag())
                .releaseTagWildcardId(from.releaseTagWildcardId());
    }

    public GitLabProjectIssueFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectIssueFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabProjectIssueFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectIssueFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabProjectIssueFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectIssueFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabProjectIssueFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabProjectIssueFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectIssueFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectIssueFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectIssueFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabProjectIssueFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabProjectIssueFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectIssueFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectIssueFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabProjectIssueFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabProjectIssueFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectIssueFilterBuilder not(final GitLabNegatedIssueFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabProjectIssueFilterBuilder or(final GitLabUnionedIssueFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabProjectIssueFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabProjectIssueFilterBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabProjectIssueFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectIssueFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectIssueFilterBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabProjectIssueFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabProjectIssueFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder epicWildcardId(final GitLabEpicWildcardId epicWildcardId) {
        this.epicWildcardId = epicWildcardId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder includeSubepics(final Boolean includeSubepics) {
        this.includeSubepics = includeSubepics;
        return this;
    }

    public GitLabProjectIssueFilterBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabProjectIssueFilterBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectIssueFilterBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabProjectIssueFilterBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabProjectIssueFilterBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabProjectIssueFilterBuilder sort(final GitLabIssueSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectIssueFilterBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectIssueFilterBuilder healthStatus(final GitLabHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabProjectIssueFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabProjectIssueFilterBuilder releaseTagWildcardId(final GitLabReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabProjectIssueFilter build() {
        return new GitLabProjectIssueFilter(search, in, assigneeId, assigneeUsername, assigneeUsernames, assigneeWildcardId, authorUsername, closedAfter, closedBefore, confidential, createdAfter, createdBefore, crmContactId, crmOrganizationId, dueAfter, dueBefore, iid, iids, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, not, or, subscribed, types, updatedAfter, updatedBefore, workItemTypeIds, customField, epicId, epicWildcardId, includeSubepics, iterationId, iterationTitle, iterationWildcardId, iterationCadenceId, weight, weightWildcardId, healthStatusFilter, status, sort, state, healthStatus, releaseTag, releaseTagWildcardId);
    }
}
