package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateBoardInput(
        @Nullable String clientMutationId,
        @Nullable String projectPath,
        @Nullable String groupPath,
        @Nullable String name,
        @Nullable Boolean hideBacklogList,
        @Nullable Boolean hideClosedList,
        @Nullable String assigneeId,
        @Nullable String milestoneId,
        @Nullable String iterationId,
        @Nullable String iterationCadenceId,
        @Nullable Integer weight,
        @Nullable List<String> labels,
        @Nullable List<String> labelIds) {
    public GitLabCreateBoardInput {
        labels = ListUtils.copy(labels);
        labelIds = ListUtils.copy(labelIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("groupPath", groupPath)
                .value("name", name)
                .value("hideBacklogList", hideBacklogList)
                .value("hideClosedList", hideClosedList)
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
