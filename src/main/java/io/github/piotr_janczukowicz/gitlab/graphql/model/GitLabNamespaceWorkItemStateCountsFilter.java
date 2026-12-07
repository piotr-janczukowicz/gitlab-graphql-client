package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabNamespaceWorkItemStateCountsFilter(
        @Nullable String search,
        @Nullable List<GitLabIssuableSearchableField> in,
        @Nullable List<String> ids,
        @Nullable String authorUsername,
        @Nullable Boolean confidential,
        @Nullable List<String> assigneeUsernames,
        @Nullable GitLabAssigneeWildcardId assigneeWildcardId,
        @Nullable List<String> labelName,
        @Nullable List<String> milestoneTitle,
        @Nullable GitLabMilestoneWildcardId milestoneWildcardId,
        @Nullable String myReactionEmoji,
        @Nullable List<String> iids,
        @Nullable GitLabIssuableState state,
        @Nullable List<GitLabIssueType> types,
        @Nullable List<String> workItemTypeIds,
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter,
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant dueBefore,
        @Nullable Instant dueAfter,
        @Nullable Instant closedBefore,
        @Nullable Instant closedAfter,
        @Experimental @Nullable GitLabWorkItemRelativeDateFiltersInput relativeDateFilters,
        @Nullable GitLabSubscriptionStatus subscribed,
        @Nullable GitLabNegatedWorkItemFilterInput not,
        @Nullable GitLabUnionedWorkItemFilterInput or,
        @Experimental @Nullable GitLabHierarchyFilterInput hierarchyFilters,
        @Nullable List<String> parentIds,
        @Experimental @Nullable GitLabWorkItemParentWildcardId parentWildcardId,
        @Experimental @Nullable Boolean includeDescendantWorkItems,
        @Nullable List<String> releaseTag,
        @Nullable GitLabReleaseTagWildcardId releaseTagWildcardId,
        @Nullable String crmContactId,
        @Nullable String crmOrganizationId,
        @Nullable String iid,
        @Nullable GitLabWorkItemSort sort,
        @Nullable GitLabVerificationStatusFilterInput verificationStatusWidget,
        @Experimental @Nullable GitLabProgressFilterInput progressWidget,
        @Deprecated(since = "15.9") @Nullable GitLabRequirementLegacyFilterInput requirementLegacyWidget,
        @Nullable GitLabHealthStatusFilter healthStatusFilter,
        @Nullable String weight,
        @Nullable GitLabWeightWildcardId weightWildcardId,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField,
        @Experimental @Nullable GitLabWorkItemWidgetStatusFilterInput status,
        @Nullable List<String> iterationId,
        @Nullable GitLabIterationWildcardId iterationWildcardId,
        @Nullable List<String> iterationCadenceId,
        @Nullable Boolean includeAncestors,
        @Nullable Boolean includeDescendants,
        @Experimental @Nullable Boolean excludeProjects,
        @Experimental @Nullable Boolean excludeGroupWorkItems,
        @Experimental @Nullable Boolean includeArchived,
        @Nullable GitLabTimeframe timeframe) {
    public GitLabNamespaceWorkItemStateCountsFilter {
        in = ListUtils.copy(in);
        ids = ListUtils.copy(ids);
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        labelName = ListUtils.copy(labelName);
        milestoneTitle = ListUtils.copy(milestoneTitle);
        iids = ListUtils.copy(iids);
        types = ListUtils.copy(types);
        workItemTypeIds = ListUtils.copy(workItemTypeIds);
        parentIds = ListUtils.copy(parentIds);
        releaseTag = ListUtils.copy(releaseTag);
        customField = ListUtils.copy(customField);
        iterationId = ListUtils.copy(iterationId);
        iterationCadenceId = ListUtils.copy(iterationCadenceId);
    }
}
