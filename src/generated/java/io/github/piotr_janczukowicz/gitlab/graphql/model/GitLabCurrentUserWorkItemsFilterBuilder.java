package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCurrentUserWorkItemsFilterBuilder {

    private String search;
    private List<GitLabIssuableSearchableField> in;
    private List<String> ids;
    private String authorUsername;
    private Boolean confidential;
    private List<String> assigneeUsernames;
    private GitLabAssigneeWildcardId assigneeWildcardId;
    private List<String> labelName;
    private List<String> milestoneTitle;
    private GitLabMilestoneWildcardId milestoneWildcardId;
    private String myReactionEmoji;
    private List<String> iids;
    private GitLabIssuableState state;
    private List<GitLabIssueType> types;
    private List<String> workItemTypeIds;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant updatedBefore;
    private Instant updatedAfter;
    private Instant dueBefore;
    private Instant dueAfter;
    private Instant closedBefore;
    private Instant closedAfter;
    private GitLabWorkItemRelativeDateFiltersInput relativeDateFilters;
    private GitLabSubscriptionStatus subscribed;
    private GitLabNegatedWorkItemFilterInput not;
    private GitLabUnionedWorkItemFilterInput or;
    private GitLabHierarchyFilterInput hierarchyFilters;
    private List<String> parentIds;
    private GitLabWorkItemParentWildcardId parentWildcardId;
    private Boolean includeDescendantWorkItems;
    private List<String> releaseTag;
    private GitLabReleaseTagWildcardId releaseTagWildcardId;
    private String crmContactId;
    private String crmOrganizationId;
    private GitLabWorkItemSort sort;

    private GitLabCurrentUserWorkItemsFilterBuilder() {}

    public static GitLabCurrentUserWorkItemsFilterBuilder builder() {
        return new GitLabCurrentUserWorkItemsFilterBuilder();
    }

    public static GitLabCurrentUserWorkItemsFilterBuilder builder(final GitLabCurrentUserWorkItemsFilter from) {
        return new GitLabCurrentUserWorkItemsFilterBuilder()
                .search(from.search())
                .in(from.in())
                .ids(from.ids())
                .authorUsername(from.authorUsername())
                .confidential(from.confidential())
                .assigneeUsernames(from.assigneeUsernames())
                .assigneeWildcardId(from.assigneeWildcardId())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .milestoneWildcardId(from.milestoneWildcardId())
                .myReactionEmoji(from.myReactionEmoji())
                .iids(from.iids())
                .state(from.state())
                .types(from.types())
                .workItemTypeIds(from.workItemTypeIds())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter())
                .dueBefore(from.dueBefore())
                .dueAfter(from.dueAfter())
                .closedBefore(from.closedBefore())
                .closedAfter(from.closedAfter())
                .relativeDateFilters(from.relativeDateFilters())
                .subscribed(from.subscribed())
                .not(from.not())
                .or(from.or())
                .hierarchyFilters(from.hierarchyFilters())
                .parentIds(from.parentIds())
                .parentWildcardId(from.parentWildcardId())
                .includeDescendantWorkItems(from.includeDescendantWorkItems())
                .releaseTag(from.releaseTag())
                .releaseTagWildcardId(from.releaseTagWildcardId())
                .crmContactId(from.crmContactId())
                .crmOrganizationId(from.crmOrganizationId())
                .sort(from.sort());
    }

    public GitLabCurrentUserWorkItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder relativeDateFilters(final GitLabWorkItemRelativeDateFiltersInput relativeDateFilters) {
        this.relativeDateFilters = relativeDateFilters;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder not(final GitLabNegatedWorkItemFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder or(final GitLabUnionedWorkItemFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder hierarchyFilters(final GitLabHierarchyFilterInput hierarchyFilters) {
        this.hierarchyFilters = hierarchyFilters;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder parentWildcardId(final GitLabWorkItemParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder releaseTagWildcardId(final GitLabReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilterBuilder sort(final GitLabWorkItemSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCurrentUserWorkItemsFilter build() {
        return new GitLabCurrentUserWorkItemsFilter(search, in, ids, authorUsername, confidential, assigneeUsernames, assigneeWildcardId, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, iids, state, types, workItemTypeIds, createdBefore, createdAfter, updatedBefore, updatedAfter, dueBefore, dueAfter, closedBefore, closedAfter, relativeDateFilters, subscribed, not, or, hierarchyFilters, parentIds, parentWildcardId, includeDescendantWorkItems, releaseTag, releaseTagWildcardId, crmContactId, crmOrganizationId, sort);
    }
}
