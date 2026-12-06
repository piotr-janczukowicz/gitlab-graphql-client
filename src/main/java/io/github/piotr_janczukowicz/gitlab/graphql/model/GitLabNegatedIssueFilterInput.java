package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabNegatedIssueFilterInput(
        @Nullable String assigneeId,
        @Nullable List<String> assigneeUsernames,
        @Nullable List<String> authorUsername,
        @Nullable List<String> iids,
        @Nullable List<String> labelName,
        @Nullable List<String> milestoneTitle,
        @Nullable GitLabNegatedMilestoneWildcardId milestoneWildcardId,
        @Nullable String myReactionEmoji,
        @Nullable List<String> releaseTag,
        @Nullable List<GitLabIssueType> types,
        @Nullable String epicId,
        @Nullable String weight,
        @Nullable List<String> iterationId,
        @Nullable GitLabIterationWildcardId iterationWildcardId,
        @Nullable List<GitLabHealthStatus> healthStatusFilter,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
    public GitLabNegatedIssueFilterInput {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        authorUsername = ListUtils.copy(authorUsername);
        iids = ListUtils.copy(iids);
        labelName = ListUtils.copy(labelName);
        milestoneTitle = ListUtils.copy(milestoneTitle);
        releaseTag = ListUtils.copy(releaseTag);
        types = ListUtils.copy(types);
        iterationId = ListUtils.copy(iterationId);
        healthStatusFilter = ListUtils.copy(healthStatusFilter);
        customField = ListUtils.copy(customField);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeId", assigneeId)
                .value("assigneeUsernames", assigneeUsernames)
                .value("authorUsername", authorUsername)
                .value("iids", iids)
                .value("labelName", labelName)
                .value("milestoneTitle", milestoneTitle)
                .value("milestoneWildcardId", milestoneWildcardId, GitLabNegatedMilestoneWildcardId::value)
                .value("myReactionEmoji", myReactionEmoji)
                .value("releaseTag", releaseTag)
                .values("types", types, GitLabIssueType::value)
                .value("epicId", epicId)
                .value("weight", weight)
                .value("iterationId", iterationId)
                .value("iterationWildcardId", iterationWildcardId, GitLabIterationWildcardId::value)
                .values("healthStatusFilter", healthStatusFilter, GitLabHealthStatus::value)
                .values("customField", customField, GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable)
                .build();
    }
}
