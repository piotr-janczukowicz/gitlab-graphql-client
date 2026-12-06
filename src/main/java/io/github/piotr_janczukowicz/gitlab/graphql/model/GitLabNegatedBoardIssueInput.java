package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabNegatedBoardIssueInput(
        @Nullable List<String> labelName,
        @Nullable String authorUsername,
        @Nullable String myReactionEmoji,
        @Nullable List<String> iids,
        @Nullable String milestoneTitle,
        @Nullable List<String> assigneeUsername,
        @Nullable String releaseTag,
        @Nullable List<GitLabIssueType> types,
        @Nullable List<String> workItemTypeIds,
        @Nullable GitLabMilestoneWildcardId milestoneWildcardId,
        @Deprecated(since = "17.5") @Nullable String epicId,
        @Nullable String iterationTitle,
        @Nullable String weight,
        @Nullable List<String> iterationId,
        @Nullable List<String> authorUsernames,
        @Nullable GitLabNegatedIterationWildcardId iterationWildcardId,
        @Nullable GitLabHealthStatus healthStatusFilter,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
    public GitLabNegatedBoardIssueInput {
        labelName = ListUtils.copy(labelName);
        iids = ListUtils.copy(iids);
        assigneeUsername = ListUtils.copy(assigneeUsername);
        types = ListUtils.copy(types);
        workItemTypeIds = ListUtils.copy(workItemTypeIds);
        iterationId = ListUtils.copy(iterationId);
        authorUsernames = ListUtils.copy(authorUsernames);
        customField = ListUtils.copy(customField);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("labelName", labelName)
                .value("authorUsername", authorUsername)
                .value("myReactionEmoji", myReactionEmoji)
                .value("iids", iids)
                .value("milestoneTitle", milestoneTitle)
                .value("assigneeUsername", assigneeUsername)
                .value("releaseTag", releaseTag)
                .values("types", types, GitLabIssueType::value)
                .value("workItemTypeIds", workItemTypeIds)
                .value("milestoneWildcardId", milestoneWildcardId, GitLabMilestoneWildcardId::value)
                .value("epicId", epicId)
                .value("iterationTitle", iterationTitle)
                .value("weight", weight)
                .value("iterationId", iterationId)
                .value("authorUsernames", authorUsernames)
                .value("iterationWildcardId", iterationWildcardId, GitLabNegatedIterationWildcardId::value)
                .value("healthStatusFilter", healthStatusFilter, GitLabHealthStatus::value)
                .values("customField", customField, GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable)
                .build();
    }
}
