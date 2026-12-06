package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemSavedViewFilterInput(
        @Nullable List<String> assigneeUsernames,
        @Nullable GitLabAssigneeWildcardId assigneeWildcardId,
        @Nullable String authorUsername,
        @Nullable Instant closedAfter,
        @Nullable Instant closedBefore,
        @Nullable Boolean confidential,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable String crmContactId,
        @Nullable String crmOrganizationId,
        @Nullable Instant dueAfter,
        @Nullable Instant dueBefore,
        @Nullable Boolean excludeGroupWorkItems,
        @Nullable Boolean excludeProjects,
        @Nullable String fullPath,
        @Nullable GitLabHierarchyFilterInput hierarchyFilters,
        @Nullable String iid,
        @Nullable List<GitLabIssuableSearchableField> in,
        @Nullable Boolean includeDescendantWorkItems,
        @Nullable Boolean includeDescendants,
        @Nullable List<String> labelName,
        @Nullable List<String> milestoneTitle,
        @Nullable GitLabMilestoneWildcardId milestoneWildcardId,
        @Nullable String myReactionEmoji,
        @Nullable GitLabWorkItemSavedViewNegatedFilterInput not,
        @Nullable GitLabWorkItemSavedViewUnionedFilterInput or,
        @Experimental @Nullable GitLabWorkItemRelativeDateFiltersInput relativeDateFilters,
        @Nullable List<String> releaseTag,
        @Nullable GitLabReleaseTagWildcardId releaseTagWildcardId,
        @Nullable String search,
        @Nullable GitLabIssuableState state,
        @Nullable GitLabSubscriptionStatus subscribed,
        @Nullable List<GitLabIssueType> types,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @Nullable List<String> workItemTypeIds,
        @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField,
        @Nullable GitLabHealthStatusFilter healthStatusFilter,
        @Nullable List<String> iterationId,
        @Nullable GitLabIterationWildcardId iterationWildcardId,
        @Nullable GitLabWorkItemWidgetStatusFilterInput status,
        @Nullable String weight,
        @Nullable GitLabWeightWildcardId weightWildcardId,
        @Nullable List<String> iterationCadenceId) {
    public GitLabWorkItemSavedViewFilterInput {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        in = ListUtils.copy(in);
        labelName = ListUtils.copy(labelName);
        milestoneTitle = ListUtils.copy(milestoneTitle);
        releaseTag = ListUtils.copy(releaseTag);
        types = ListUtils.copy(types);
        workItemTypeIds = ListUtils.copy(workItemTypeIds);
        customField = ListUtils.copy(customField);
        iterationId = ListUtils.copy(iterationId);
        iterationCadenceId = ListUtils.copy(iterationCadenceId);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeUsernames", assigneeUsernames)
                .value("assigneeWildcardId", assigneeWildcardId, GitLabAssigneeWildcardId::value)
                .value("authorUsername", authorUsername)
                .value("closedAfter", closedAfter, Object::toString)
                .value("closedBefore", closedBefore, Object::toString)
                .value("confidential", confidential)
                .value("createdAfter", createdAfter, Object::toString)
                .value("createdBefore", createdBefore, Object::toString)
                .value("crmContactId", crmContactId)
                .value("crmOrganizationId", crmOrganizationId)
                .value("dueAfter", dueAfter, Object::toString)
                .value("dueBefore", dueBefore, Object::toString)
                .value("excludeGroupWorkItems", excludeGroupWorkItems)
                .value("excludeProjects", excludeProjects)
                .value("fullPath", fullPath)
                .value("hierarchyFilters", hierarchyFilters, GitLabHierarchyFilterInput::toVariable)
                .value("iid", iid)
                .values("in", in, GitLabIssuableSearchableField::value)
                .value("includeDescendantWorkItems", includeDescendantWorkItems)
                .value("includeDescendants", includeDescendants)
                .value("labelName", labelName)
                .value("milestoneTitle", milestoneTitle)
                .value("milestoneWildcardId", milestoneWildcardId, GitLabMilestoneWildcardId::value)
                .value("myReactionEmoji", myReactionEmoji)
                .value("not", not, GitLabWorkItemSavedViewNegatedFilterInput::toVariable)
                .value("or", or, GitLabWorkItemSavedViewUnionedFilterInput::toVariable)
                .value("relativeDateFilters", relativeDateFilters, GitLabWorkItemRelativeDateFiltersInput::toVariable)
                .value("releaseTag", releaseTag)
                .value("releaseTagWildcardId", releaseTagWildcardId, GitLabReleaseTagWildcardId::value)
                .value("search", search)
                .value("state", state, GitLabIssuableState::value)
                .value("subscribed", subscribed, GitLabSubscriptionStatus::value)
                .values("types", types, GitLabIssueType::value)
                .value("updatedAfter", updatedAfter, Object::toString)
                .value("updatedBefore", updatedBefore, Object::toString)
                .value("workItemTypeIds", workItemTypeIds)
                .values("customField", customField, GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable)
                .value("healthStatusFilter", healthStatusFilter, GitLabHealthStatusFilter::value)
                .value("iterationId", iterationId)
                .value("iterationWildcardId", iterationWildcardId, GitLabIterationWildcardId::value)
                .value("status", status, GitLabWorkItemWidgetStatusFilterInput::toVariable)
                .value("weight", weight)
                .value("weightWildcardId", weightWildcardId, GitLabWeightWildcardId::value)
                .value("iterationCadenceId", iterationCadenceId)
                .build();
    }
}
