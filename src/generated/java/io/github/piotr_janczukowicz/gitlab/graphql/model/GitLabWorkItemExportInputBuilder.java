package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabWorkItemExportInputBuilder {

    private String clientMutationId;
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
    private String projectPath;
    private List<GitLabAvailableExportFields> selectedFields;
    private GitLabHealthStatusFilter healthStatusFilter;
    private List<String> iterationId;
    private GitLabIterationWildcardId iterationWildcardId;
    private List<String> iterationCadenceId;
    private String weight;
    private GitLabWeightWildcardId weightWildcardId;
    private GitLabWorkItemWidgetStatusFilterInput status;

    private GitLabWorkItemExportInputBuilder() {}

    public static GitLabWorkItemExportInputBuilder builder() {
        return new GitLabWorkItemExportInputBuilder();
    }

    public static GitLabWorkItemExportInputBuilder builder(final GitLabWorkItemExportInput from) {
        return new GitLabWorkItemExportInputBuilder()
                .clientMutationId(from.clientMutationId())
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
                .projectPath(from.projectPath())
                .selectedFields(from.selectedFields())
                .healthStatusFilter(from.healthStatusFilter())
                .iterationId(from.iterationId())
                .iterationWildcardId(from.iterationWildcardId())
                .iterationCadenceId(from.iterationCadenceId())
                .weight(from.weight())
                .weightWildcardId(from.weightWildcardId())
                .status(from.status());
    }

    public GitLabWorkItemExportInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabWorkItemExportInputBuilder in(final List<GitLabIssuableSearchableField> in) {
        this.in = in;
        return this;
    }

    public GitLabWorkItemExportInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabWorkItemExportInputBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabWorkItemExportInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemExportInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabWorkItemExportInputBuilder assigneeWildcardId(final GitLabAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabWorkItemExportInputBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabWorkItemExportInputBuilder milestoneWildcardId(final GitLabMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabWorkItemExportInputBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabWorkItemExportInputBuilder state(final GitLabIssuableState state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemExportInputBuilder types(final List<GitLabIssueType> types) {
        this.types = types;
        return this;
    }

    public GitLabWorkItemExportInputBuilder workItemTypeIds(final List<String> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabWorkItemExportInputBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabWorkItemExportInputBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabWorkItemExportInputBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabWorkItemExportInputBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabWorkItemExportInputBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabWorkItemExportInputBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabWorkItemExportInputBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabWorkItemExportInputBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabWorkItemExportInputBuilder relativeDateFilters(final GitLabWorkItemRelativeDateFiltersInput relativeDateFilters) {
        this.relativeDateFilters = relativeDateFilters;
        return this;
    }

    public GitLabWorkItemExportInputBuilder subscribed(final GitLabSubscriptionStatus subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabWorkItemExportInputBuilder not(final GitLabNegatedWorkItemFilterInput not) {
        this.not = not;
        return this;
    }

    public GitLabWorkItemExportInputBuilder or(final GitLabUnionedWorkItemFilterInput or) {
        this.or = or;
        return this;
    }

    public GitLabWorkItemExportInputBuilder hierarchyFilters(final GitLabHierarchyFilterInput hierarchyFilters) {
        this.hierarchyFilters = hierarchyFilters;
        return this;
    }

    public GitLabWorkItemExportInputBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabWorkItemExportInputBuilder parentWildcardId(final GitLabWorkItemParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabWorkItemExportInputBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabWorkItemExportInputBuilder releaseTagWildcardId(final GitLabReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabWorkItemExportInputBuilder selectedFields(final List<GitLabAvailableExportFields> selectedFields) {
        this.selectedFields = selectedFields;
        return this;
    }

    public GitLabWorkItemExportInputBuilder healthStatusFilter(final GitLabHealthStatusFilter healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabWorkItemExportInputBuilder iterationId(final List<String> iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder iterationWildcardId(final GitLabIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder iterationCadenceId(final List<String> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWorkItemExportInputBuilder weightWildcardId(final GitLabWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabWorkItemExportInputBuilder status(final GitLabWorkItemWidgetStatusFilterInput status) {
        this.status = status;
        return this;
    }

    public GitLabWorkItemExportInput build() {
        return new GitLabWorkItemExportInput(clientMutationId, search, in, ids, authorUsername, confidential, assigneeUsernames, assigneeWildcardId, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, iids, state, types, workItemTypeIds, createdBefore, createdAfter, updatedBefore, updatedAfter, dueBefore, dueAfter, closedBefore, closedAfter, relativeDateFilters, subscribed, not, or, hierarchyFilters, parentIds, parentWildcardId, includeDescendantWorkItems, releaseTag, releaseTagWildcardId, crmContactId, crmOrganizationId, projectPath, selectedFields, healthStatusFilter, iterationId, iterationWildcardId, iterationCadenceId, weight, weightWildcardId, status);
    }
}
