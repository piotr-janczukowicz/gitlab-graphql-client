package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateIssueInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable LocalDate dueDate,
        @Nullable Boolean confidential,
        @Nullable Boolean locked,
        @Nullable GitLabIssueType type,
        String projectPath,
        @Nullable Integer iid,
        String title,
        @Nullable String milestoneId,
        @Nullable List<String> labels,
        @Nullable List<String> labelIds,
        @Nullable Instant createdAt,
        @Nullable String mergeRequestToResolveDiscussionsOf,
        @Nullable String discussionToResolve,
        @Nullable List<String> assigneeIds,
        @Nullable String moveBeforeId,
        @Nullable String moveAfterId,
        @Nullable GitLabHealthStatus healthStatus,
        @Nullable Integer weight,
        @Deprecated(since = "17.5") @Nullable String epicId,
        @Nullable String iterationId,
        @Nullable GitLabIssueCreationIterationWildcardId iterationWildcardId,
        @Nullable String iterationCadenceId,
        @Nullable String statusId) {
    public GitLabCreateIssueInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(title, "title");
        labels = ListUtils.copy(labels);
        labelIds = ListUtils.copy(labelIds);
        assigneeIds = ListUtils.copy(assigneeIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("dueDate", dueDate, Object::toString)
                .value("confidential", confidential)
                .value("locked", locked)
                .value("type", type, GitLabIssueType::value)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("title", title)
                .value("milestoneId", milestoneId)
                .value("labels", labels)
                .value("labelIds", labelIds)
                .value("createdAt", createdAt, Object::toString)
                .value("mergeRequestToResolveDiscussionsOf", mergeRequestToResolveDiscussionsOf)
                .value("discussionToResolve", discussionToResolve)
                .value("assigneeIds", assigneeIds)
                .value("moveBeforeId", moveBeforeId)
                .value("moveAfterId", moveAfterId)
                .value("healthStatus", healthStatus, GitLabHealthStatus::value)
                .value("weight", weight)
                .value("epicId", epicId)
                .value("iterationId", iterationId)
                .value("iterationWildcardId", iterationWildcardId, GitLabIssueCreationIterationWildcardId::value)
                .value("iterationCadenceId", iterationCadenceId)
                .value("statusId", statusId)
                .build();
    }
}
