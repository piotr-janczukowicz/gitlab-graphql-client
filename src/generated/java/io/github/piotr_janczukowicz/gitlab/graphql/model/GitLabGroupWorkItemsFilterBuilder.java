package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsFilterBuilder {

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

    private GitLabGroupWorkItemsFilterBuilder() {}

    public static GitLabGroupWorkItemsFilterBuilder builder() {
        return new GitLabGroupWorkItemsFilterBuilder();
    }

    public static GitLabGroupWorkItemsFilterBuilder builder(final GitLabGroupWorkItemsFilter from) {
        return new GitLabGroupWorkItemsFilterBuilder()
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

    public GitLabGroupWorkItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder relativeDateFilters(final GitLabWorkItemRelativeDateFiltersInput relativeDateFilters) {
        this.relativeDateFilters = relativeDateFilters;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder not(final GitLabNegatedWorkItemFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder or(final GitLabUnionedWorkItemFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder hierarchyFilters(final GitLabHierarchyFilterInput hierarchyFilters) {
        this.hierarchyFilters = hierarchyFilters;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder parentWildcardId(final GitLabWorkItemParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder releaseTagWildcardId(final GitLabReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder sort(final GitLabWorkItemSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder verificationStatusWidget(final GitLabVerificationStatusFilterInput verificationStatusWidget) {
        this.verificationStatusWidget = verificationStatusWidget;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder progressWidget(final GitLabProgressFilterInput progressWidget) {
        this.progressWidget = progressWidget;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder requirementLegacyWidget(final GitLabRequirementLegacyFilterInput requirementLegacyWidget) {
        this.requirementLegacyWidget = requirementLegacyWidget;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder customField(final List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
        this.customField = customField;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder excludeProjects(final Boolean excludeProjects) {
        this.excludeProjects = excludeProjects;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder excludeGroupWorkItems(final Boolean excludeGroupWorkItems) {
        this.excludeGroupWorkItems = excludeGroupWorkItems;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabGroupWorkItemsFilterBuilder timeframe(final GitLabTimeframe timeframe) {
        this.timeframe = timeframe;
        return this;
    }

    public GitLabGroupWorkItemsFilter build() {
        return new GitLabGroupWorkItemsFilter(search, in, ids, authorUsername, confidential, assigneeUsernames, assigneeWildcardId, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, iids, state, types, workItemTypeIds, createdBefore, createdAfter, updatedBefore, updatedAfter, dueBefore, dueAfter, closedBefore, closedAfter, relativeDateFilters, subscribed, not, or, hierarchyFilters, parentIds, parentWildcardId, includeDescendantWorkItems, releaseTag, releaseTagWildcardId, crmContactId, crmOrganizationId, iid, sort, verificationStatusWidget, progressWidget, requirementLegacyWidget, healthStatusFilter, weight, weightWildcardId, customField, status, iterationId, iterationWildcardId, iterationCadenceId, includeAncestors, includeDescendants, excludeProjects, excludeGroupWorkItems, includeArchived, timeframe);
    }
}
