package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabNamespaceWorkItemsFilterBuilder {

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

    private GitLabNamespaceWorkItemsFilterBuilder() {}

    public static GitLabNamespaceWorkItemsFilterBuilder builder() {
        return new GitLabNamespaceWorkItemsFilterBuilder();
    }

    public static GitLabNamespaceWorkItemsFilterBuilder builder(final GitLabNamespaceWorkItemsFilter from) {
        return new GitLabNamespaceWorkItemsFilterBuilder()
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

    public GitLabNamespaceWorkItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder relativeDateFilters(final GitLabWorkItemRelativeDateFiltersInput relativeDateFilters) {
        this.relativeDateFilters = relativeDateFilters;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder not(final GitLabNegatedWorkItemFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder or(final GitLabUnionedWorkItemFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder hierarchyFilters(final GitLabHierarchyFilterInput hierarchyFilters) {
        this.hierarchyFilters = hierarchyFilters;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder parentWildcardId(final GitLabWorkItemParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder releaseTagWildcardId(final GitLabReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder sort(final GitLabWorkItemSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder verificationStatusWidget(final GitLabVerificationStatusFilterInput verificationStatusWidget) {
        this.verificationStatusWidget = verificationStatusWidget;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder progressWidget(final GitLabProgressFilterInput progressWidget) {
        this.progressWidget = progressWidget;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder requirementLegacyWidget(final GitLabRequirementLegacyFilterInput requirementLegacyWidget) {
        this.requirementLegacyWidget = requirementLegacyWidget;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder excludeProjects(final Boolean excludeProjects) {
        this.excludeProjects = excludeProjects;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder excludeGroupWorkItems(final Boolean excludeGroupWorkItems) {
        this.excludeGroupWorkItems = excludeGroupWorkItems;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabNamespaceWorkItemsFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabNamespaceWorkItemsFilter build() {
        return new GitLabNamespaceWorkItemsFilter(search, in, ids, authorUsername, confidential, assigneeUsernames, assigneeWildcardId, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, iids, state, types, workItemTypeIds, createdBefore, createdAfter, updatedBefore, updatedAfter, dueBefore, dueAfter, closedBefore, closedAfter, relativeDateFilters, subscribed, not, or, hierarchyFilters, parentIds, parentWildcardId, includeDescendantWorkItems, releaseTag, releaseTagWildcardId, crmContactId, crmOrganizationId, iid, sort, verificationStatusWidget, progressWidget, requirementLegacyWidget, healthStatusFilter, weight, weightWildcardId, customField, status, iterationId, iterationWildcardId, iterationCadenceId, includeAncestors, includeDescendants, excludeProjects, excludeGroupWorkItems, includeArchived, timeframe);
    }
}
