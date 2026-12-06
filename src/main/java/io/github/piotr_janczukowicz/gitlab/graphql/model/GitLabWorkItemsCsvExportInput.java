package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemsCsvExportInput(
        @Nullable String clientMutationId,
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
        String projectPath,
        @Nullable List<GitLabAvailableExportFields> selectedFields,
        @Experimental @Nullable GitLabHealthStatusFilter healthStatusFilter,
        @Experimental @Nullable List<String> iterationId,
        @Experimental @Nullable GitLabIterationWildcardId iterationWildcardId,
        @Experimental @Nullable List<String> iterationCadenceId,
        @Experimental @Nullable String weight,
        @Experimental @Nullable GitLabWeightWildcardId weightWildcardId,
        @Experimental @Nullable GitLabWorkItemWidgetStatusFilterInput status) {
    public GitLabWorkItemsCsvExportInput {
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
        requireNonNull(projectPath, "projectPath");
        selectedFields = ListUtils.copy(selectedFields);
        iterationId = ListUtils.copy(iterationId);
        iterationCadenceId = ListUtils.copy(iterationCadenceId);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("search", search)
                .values("in", in, GitLabIssuableSearchableField::value)
                .value("ids", ids)
                .value("authorUsername", authorUsername)
                .value("confidential", confidential)
                .value("assigneeUsernames", assigneeUsernames)
                .value("assigneeWildcardId", assigneeWildcardId, GitLabAssigneeWildcardId::value)
                .value("labelName", labelName)
                .value("milestoneTitle", milestoneTitle)
                .value("milestoneWildcardId", milestoneWildcardId, GitLabMilestoneWildcardId::value)
                .value("myReactionEmoji", myReactionEmoji)
                .value("iids", iids)
                .value("state", state, GitLabIssuableState::value)
                .values("types", types, GitLabIssueType::value)
                .value("workItemTypeIds", workItemTypeIds)
                .value("createdBefore", createdBefore, Object::toString)
                .value("createdAfter", createdAfter, Object::toString)
                .value("updatedBefore", updatedBefore, Object::toString)
                .value("updatedAfter", updatedAfter, Object::toString)
                .value("dueBefore", dueBefore, Object::toString)
                .value("dueAfter", dueAfter, Object::toString)
                .value("closedBefore", closedBefore, Object::toString)
                .value("closedAfter", closedAfter, Object::toString)
                .value("relativeDateFilters", relativeDateFilters, GitLabWorkItemRelativeDateFiltersInput::toVariable)
                .value("subscribed", subscribed, GitLabSubscriptionStatus::value)
                .value("not", not, GitLabNegatedWorkItemFilterInput::toVariable)
                .value("or", or, GitLabUnionedWorkItemFilterInput::toVariable)
                .value("hierarchyFilters", hierarchyFilters, GitLabHierarchyFilterInput::toVariable)
                .value("parentIds", parentIds)
                .value("parentWildcardId", parentWildcardId, GitLabWorkItemParentWildcardId::value)
                .value("includeDescendantWorkItems", includeDescendantWorkItems)
                .value("releaseTag", releaseTag)
                .value("releaseTagWildcardId", releaseTagWildcardId, GitLabReleaseTagWildcardId::value)
                .value("crmContactId", crmContactId)
                .value("crmOrganizationId", crmOrganizationId)
                .value("projectPath", projectPath)
                .values("selectedFields", selectedFields, GitLabAvailableExportFields::value)
                .value("healthStatusFilter", healthStatusFilter, GitLabHealthStatusFilter::value)
                .value("iterationId", iterationId)
                .value("iterationWildcardId", iterationWildcardId, GitLabIterationWildcardId::value)
                .value("iterationCadenceId", iterationCadenceId)
                .value("weight", weight)
                .value("weightWildcardId", weightWildcardId, GitLabWeightWildcardId::value)
                .value("status", status, GitLabWorkItemWidgetStatusFilterInput::toVariable)
                .build();
    }
}
