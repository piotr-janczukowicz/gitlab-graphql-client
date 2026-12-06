package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabBoardListCreateInput(
        @Nullable String clientMutationId,
        @Nullable Boolean backlog,
        @Nullable String labelId,
        String boardId,
        @Nullable Integer position,
        @Nullable String milestoneId,
        @Nullable String iterationId,
        @Nullable String assigneeId,
        @Experimental @Nullable String statusId) {
    public GitLabBoardListCreateInput {
        requireNonNull(boardId, "boardId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("backlog", backlog)
                .value("labelId", labelId)
                .value("boardId", boardId)
                .value("position", position)
                .value("milestoneId", milestoneId)
                .value("iterationId", iterationId)
                .value("assigneeId", assigneeId)
                .value("statusId", statusId)
                .build();
    }
}
