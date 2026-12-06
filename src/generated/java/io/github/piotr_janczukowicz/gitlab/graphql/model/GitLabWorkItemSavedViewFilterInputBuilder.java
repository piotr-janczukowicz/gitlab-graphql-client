package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWorkItemSavedViewFilterInputBuilder {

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
    private Boolean excludeGroupWorkItems;
    private Boolean excludeProjects;
    private String fullPath;
    private GitLabHierarchyFilterInput hierarchyFilters;
    private String iid;
    private List<GitLabIssuableSearchableField> in;
    private Boolean includeDescendantWorkItems;
    private Boolean includeDescendants;
    private List<String> labelName;
    private List<String> milestoneTitle;
    private GitLabMilestoneWildcardId milestoneWildcardId;
    private String myReactionEmoji;
    private GitLabWorkItemSavedViewNegatedFilterInput not;
    private GitLabWorkItemSavedViewUnionedFilterInput or;
    private GitLabWorkItemRelativeDateFiltersInput relativeDateFilters;
    private List<String> releaseTag;
    private GitLabReleaseTagWildcardId releaseTagWildcardId;
    private String search;
    private GitLabIssuableState state;
    private GitLabSubscriptionStatus subscribed;
    private List<GitLabIssueType> types;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private List<String> workItemTypeIds;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;
    private GitLabHealthStatusFilter healthStatusFilter;
    private List<String> iterationId;
    private GitLabIterationWildcardId iterationWildcardId;
    private GitLabWorkItemWidgetStatusFilterInput status;
    private String weight;
    private GitLabWeightWildcardId weightWildcardId;
    private List<String> iterationCadenceId;

    private GitLabWorkItemSavedViewFilterInputBuilder() {}

    public static GitLabWorkItemSavedViewFilterInputBuilder builder() {
        return new GitLabWorkItemSavedViewFilterInputBuilder();
    }

    public static GitLabWorkItemSavedViewFilterInputBuilder builder(final GitLabWorkItemSavedViewFilterInput from) {
        return new GitLabWorkItemSavedViewFilterInputBuilder()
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
                .excludeGroupWorkItems(from.excludeGroupWorkItems())
                .excludeProjects(from.excludeProjects())
                .fullPath(from.fullPath())
                .hierarchyFilters(from.hierarchyFilters())
                .iid(from.iid())
                .in(from.in())
                .includeDescendantWorkItems(from.includeDescendantWorkItems())
                .includeDescendants(from.includeDescendants())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .milestoneWildcardId(from.milestoneWildcardId())
                .myReactionEmoji(from.myReactionEmoji())
                .not(from.not())
                .or(from.or())
                .relativeDateFilters(from.relativeDateFilters())
                .releaseTag(from.releaseTag())
                .releaseTagWildcardId(from.releaseTagWildcardId())
                .search(from.search())
                .state(from.state())
                .subscribed(from.subscribed())
                .types(from.types())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .workItemTypeIds(from.workItemTypeIds())
                .customField(from.customField())
                .healthStatusFilter(from.healthStatusFilter())
                .iterationId(from.iterationId())
                .iterationWildcardId(from.iterationWildcardId())
                .status(from.status())
                .weight(from.weight())
                .weightWildcardId(from.weightWildcardId())
                .iterationCadenceId(from.iterationCadenceId());
    }

    public GitLabWorkItemSavedViewFilterInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder excludeGroupWorkItems(final Boolean excludeGroupWorkItems) {
        this.excludeGroupWorkItems = excludeGroupWorkItems;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder excludeProjects(final Boolean excludeProjects) {
        this.excludeProjects = excludeProjects;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder hierarchyFilters(final GitLabHierarchyFilterInput hierarchyFilters) {
        this.hierarchyFilters = hierarchyFilters;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder not(final GitLabWorkItemSavedViewNegatedFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder or(final GitLabWorkItemSavedViewUnionedFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder relativeDateFilters(final GitLabWorkItemRelativeDateFiltersInput relativeDateFilters) {
        this.relativeDateFilters = relativeDateFilters;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder releaseTagWildcardId(final GitLabReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInputBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabWorkItemSavedViewFilterInput build() {
        return new GitLabWorkItemSavedViewFilterInput(assigneeUsernames, assigneeWildcardId, authorUsername, closedAfter, closedBefore, confidential, createdAfter, createdBefore, crmContactId, crmOrganizationId, dueAfter, dueBefore, excludeGroupWorkItems, excludeProjects, fullPath, hierarchyFilters, iid, in, includeDescendantWorkItems, includeDescendants, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, not, or, relativeDateFilters, releaseTag, releaseTagWildcardId, search, state, subscribed, types, updatedAfter, updatedBefore, workItemTypeIds, customField, healthStatusFilter, iterationId, iterationWildcardId, status, weight, weightWildcardId, iterationCadenceId);
    }
}
