package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateIssueInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Nullable String description,
        @Nullable LocalDate dueDate,
        @Nullable Boolean confidential,
        @Nullable Boolean locked,
        @Nullable GitLabIssueType type,
        @Experimental @Nullable Integer lockVersion,
        @Nullable String title,
        @Nullable OptionalNull<String> milestoneId,
        @Nullable List<String> addLabelIds,
        @Nullable List<String> removeLabelIds,
        @Nullable List<String> labelIds,
        @Nullable GitLabIssueStateEvent stateEvent,
        @Nullable OptionalNull<String> timeEstimate,
        @Nullable GitLabHealthStatus healthStatus,
        @Nullable Integer weight,
        @Deprecated(since = "17.5") @Nullable OptionalNull<String> epicId) {
    public GitLabUpdateIssueInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        addLabelIds = ListUtils.copy(addLabelIds);
        removeLabelIds = ListUtils.copy(removeLabelIds);
        labelIds = ListUtils.copy(labelIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("description", description)
                .value("dueDate", dueDate, Object::toString)
                .value("confidential", confidential)
                .value("locked", locked)
                .value("type", type, GitLabIssueType::value)
                .value("lockVersion", lockVersion)
                .value("title", title)
                .clearable("milestoneId", milestoneId)
                .value("addLabelIds", addLabelIds)
                .value("removeLabelIds", removeLabelIds)
                .value("labelIds", labelIds)
                .value("stateEvent", stateEvent, GitLabIssueStateEvent::value)
                .clearable("timeEstimate", timeEstimate)
                .value("healthStatus", healthStatus, GitLabHealthStatus::value)
                .value("weight", weight)
                .clearable("epicId", epicId)
                .build();
    }
}
