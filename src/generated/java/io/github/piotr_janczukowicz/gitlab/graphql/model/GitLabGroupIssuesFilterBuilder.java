package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupIssuesFilterBuilder {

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
    private Boolean includeSubgroups;
    private Boolean includeArchived;

    private GitLabGroupIssuesFilterBuilder() {}

    public static GitLabGroupIssuesFilterBuilder builder() {
        return new GitLabGroupIssuesFilterBuilder();
    }

    public static GitLabGroupIssuesFilterBuilder builder(final GitLabGroupIssuesFilter from) {
        return new GitLabGroupIssuesFilterBuilder()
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
                .includeSubgroups(from.includeSubgroups())
                .includeArchived(from.includeArchived());
    }

    public GitLabGroupIssuesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder not(final GitLabNegatedIssueFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder or(final GitLabUnionedIssueFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder epicWildcardId(final GitLabEpicWildcardId epicWildcardId) {
        this.epicWildcardId = epicWildcardId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder includeSubepics(final Boolean includeSubepics) {
        this.includeSubepics = includeSubepics;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder sort(final GitLabIssueSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder healthStatus(final GitLabHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabGroupIssuesFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabGroupIssuesFilter build() {
        return new GitLabGroupIssuesFilter(search, in, assigneeId, assigneeUsername, assigneeUsernames, assigneeWildcardId, authorUsername, closedAfter, closedBefore, confidential, createdAfter, createdBefore, crmContactId, crmOrganizationId, dueAfter, dueBefore, iid, iids, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, not, or, subscribed, types, updatedAfter, updatedBefore, workItemTypeIds, customField, epicId, epicWildcardId, includeSubepics, iterationId, iterationTitle, iterationWildcardId, iterationCadenceId, weight, weightWildcardId, healthStatusFilter, status, sort, state, healthStatus, includeSubgroups, includeArchived);
    }
}
