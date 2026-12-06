package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemSavedViewNegatedFilterInput(
        @Nullable List<String> assigneeUsernames,
        @Nullable List<String> authorUsername,
        @Nullable List<String> labelName,
        @Nullable List<String> milestoneTitle,
        @Nullable GitLabNegatedMilestoneWildcardId milestoneWildcardId,
        @Nullable String myReactionEmoji,
        @Nullable List<String> parentIds,
        @Nullable List<String> releaseTag,
        @Nullable List<GitLabIssueType> types,
        @Nullable List<String> workItemTypeIds,
        @Nullable List<GitLabHealthStatus> healthStatusFilter,
        @Nullable String weight,
        @Nullable List<String> iterationId,
        @Nullable GitLabIterationWildcardId iterationWildcardId,
        @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
    public GitLabWorkItemSavedViewNegatedFilterInput {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        authorUsername = ListUtils.copy(authorUsername);
        labelName = ListUtils.copy(labelName);
        milestoneTitle = ListUtils.copy(milestoneTitle);
        parentIds = ListUtils.copy(parentIds);
        releaseTag = ListUtils.copy(releaseTag);
        types = ListUtils.copy(types);
        workItemTypeIds = ListUtils.copy(workItemTypeIds);
        healthStatusFilter = ListUtils.copy(healthStatusFilter);
        iterationId = ListUtils.copy(iterationId);
        customField = ListUtils.copy(customField);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeUsernames", assigneeUsernames)
                .value("authorUsername", authorUsername)
                .value("labelName", labelName)
                .value("milestoneTitle", milestoneTitle)
                .value("milestoneWildcardId", milestoneWildcardId, GitLabNegatedMilestoneWildcardId::value)
                .value("myReactionEmoji", myReactionEmoji)
                .value("parentIds", parentIds)
                .value("releaseTag", releaseTag)
                .values("types", types, GitLabIssueType::value)
                .value("workItemTypeIds", workItemTypeIds)
                .values("healthStatusFilter", healthStatusFilter, GitLabHealthStatus::value)
                .value("weight", weight)
                .value("iterationId", iterationId)
                .value("iterationWildcardId", iterationWildcardId, GitLabIterationWildcardId::value)
                .values("customField", customField, GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable)
                .build();
    }
}
