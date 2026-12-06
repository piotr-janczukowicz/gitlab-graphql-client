package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabQueryIssuesFilterBuilder {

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
    private Boolean includeArchived;
    private GitLabIssuableState state;

    private GitLabQueryIssuesFilterBuilder() {}

    public static GitLabQueryIssuesFilterBuilder builder() {
        return new GitLabQueryIssuesFilterBuilder();
    }

    public static GitLabQueryIssuesFilterBuilder builder(final GitLabQueryIssuesFilter from) {
        return new GitLabQueryIssuesFilterBuilder()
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
                .includeArchived(from.includeArchived())
                .state(from.state());
    }

    public GitLabQueryIssuesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder not(final GitLabNegatedIssueFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder or(final GitLabUnionedIssueFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder epicWildcardId(final GitLabEpicWildcardId epicWildcardId) {
        this.epicWildcardId = epicWildcardId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder includeSubepics(final Boolean includeSubepics) {
        this.includeSubepics = includeSubepics;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder sort(final GitLabIssueSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabQueryIssuesFilterBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabQueryIssuesFilter build() {
        return new GitLabQueryIssuesFilter(search, in, assigneeId, assigneeUsername, assigneeUsernames, assigneeWildcardId, authorUsername, closedAfter, closedBefore, confidential, createdAfter, createdBefore, crmContactId, crmOrganizationId, dueAfter, dueBefore, iid, iids, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, not, or, subscribed, types, updatedAfter, updatedBefore, workItemTypeIds, customField, epicId, epicWildcardId, includeSubepics, iterationId, iterationTitle, iterationWildcardId, iterationCadenceId, weight, weightWildcardId, healthStatusFilter, status, sort, includeArchived, state);
    }
}
