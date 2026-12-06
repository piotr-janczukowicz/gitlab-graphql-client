package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateBoardInput(
        @Nullable String clientMutationId,
        @Nullable String name,
        @Nullable Boolean hideBacklogList,
        @Nullable Boolean hideClosedList,
        String id,
        @Nullable String assigneeId,
        @Nullable String milestoneId,
        @Nullable String iterationId,
        @Nullable String iterationCadenceId,
        @Nullable Integer weight,
        @Nullable List<String> labels,
        @Nullable List<String> labelIds) {
    public GitLabUpdateBoardInput {
        requireNonNull(id, "id");
        labels = ListUtils.copy(labels);
        labelIds = ListUtils.copy(labelIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("hideBacklogList", hideBacklogList)
                .value("hideClosedList", hideClosedList)
                .value("id", id)
                .value("assigneeId", assigneeId)
                .value("milestoneId", milestoneId)
                .value("iterationId", iterationId)
                .value("iterationCadenceId", iterationCadenceId)
                .value("weight", weight)
                .value("labels", labels)
                .value("labelIds", labelIds)
                .build();
    }
}
