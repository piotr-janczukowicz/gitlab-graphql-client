package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabNamespaceWorkItemStateCountsFilterBuilder {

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
    private String iid;
    private GitLabWorkItemSort sort;
    private GitLabVerificationStatusFilterInput verificationStatusWidget;
    private GitLabProgressFilterInput progressWidget;
    private GitLabRequirementLegacyFilterInput requirementLegacyWidget;
    private GitLabHealthStatusFilter healthStatusFilter;
    private String weight;
    private GitLabWeightWildcardId weightWildcardId;
    private List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField;
    private GitLabWorkItemWidgetStatusFilterInput status;
    private List<String> iterationId;
    private GitLabIterationWildcardId iterationWildcardId;
    private List<String> iterationCadenceId;
    private Boolean includeAncestors;
    private Boolean includeDescendants;
    private Boolean excludeProjects;
    private Boolean excludeGroupWorkItems;
    private Boolean includeArchived;
    private GitLabTimeframe timeframe;

    private GitLabNamespaceWorkItemStateCountsFilterBuilder() {}

    public static GitLabNamespaceWorkItemStateCountsFilterBuilder builder() {
        return new GitLabNamespaceWorkItemStateCountsFilterBuilder();
    }

    public static GitLabNamespaceWorkItemStateCountsFilterBuilder builder(final GitLabNamespaceWorkItemStateCountsFilter from) {
        return new GitLabNamespaceWorkItemStateCountsFilterBuilder()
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
                .iid(from.iid())
                .sort(from.sort())
                .verificationStatusWidget(from.verificationStatusWidget())
                .progressWidget(from.progressWidget())
                .requirementLegacyWidget(from.requirementLegacyWidget())
                .healthStatusFilter(from.healthStatusFilter())
                .weight(from.weight())
                .weightWildcardId(from.weightWildcardId())
                .customField(from.customField())
                .status(from.status())
                .iterationId(from.iterationId())
                .iterationWildcardId(from.iterationWildcardId())
                .iterationCadenceId(from.iterationCadenceId())
                .includeAncestors(from.includeAncestors())
                .includeDescendants(from.includeDescendants())
                .excludeProjects(from.excludeProjects())
                .excludeGroupWorkItems(from.excludeGroupWorkItems())
                .includeArchived(from.includeArchived())
                .timeframe(from.timeframe());
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder relativeDateFilters(final GitLabWorkItemRelativeDateFiltersInput relativeDateFilters) {
        this.relativeDateFilters = relativeDateFilters;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder not(final GitLabNegatedWorkItemFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder or(final GitLabUnionedWorkItemFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder hierarchyFilters(final GitLabHierarchyFilterInput hierarchyFilters) {
        this.hierarchyFilters = hierarchyFilters;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder parentWildcardId(final GitLabWorkItemParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder releaseTagWildcardId(final GitLabReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder sort(final GitLabWorkItemSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder verificationStatusWidget(final GitLabVerificationStatusFilterInput verificationStatusWidget) {
        this.verificationStatusWidget = verificationStatusWidget;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder progressWidget(final GitLabProgressFilterInput progressWidget) {
        this.progressWidget = progressWidget;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder requirementLegacyWidget(final GitLabRequirementLegacyFilterInput requirementLegacyWidget) {
        this.requirementLegacyWidget = requirementLegacyWidget;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder excludeProjects(final Boolean excludeProjects) {
        this.excludeProjects = excludeProjects;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder excludeGroupWorkItems(final Boolean excludeGroupWorkItems) {
        this.excludeGroupWorkItems = excludeGroupWorkItems;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabNamespaceWorkItemStateCountsFilter build() {
        return new GitLabNamespaceWorkItemStateCountsFilter(search, in, ids, authorUsername, confidential, assigneeUsernames, assigneeWildcardId, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, iids, state, types, workItemTypeIds, createdBefore, createdAfter, updatedBefore, updatedAfter, dueBefore, dueAfter, closedBefore, closedAfter, relativeDateFilters, subscribed, not, or, hierarchyFilters, parentIds, parentWildcardId, includeDescendantWorkItems, releaseTag, releaseTagWildcardId, crmContactId, crmOrganizationId, iid, sort, verificationStatusWidget, progressWidget, requirementLegacyWidget, healthStatusFilter, weight, weightWildcardId, customField, status, iterationId, iterationWildcardId, iterationCadenceId, includeAncestors, includeDescendants, excludeProjects, excludeGroupWorkItems, includeArchived, timeframe);
    }
}
