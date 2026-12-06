package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabEpicMoveListInput(
        @Nullable String clientMutationId,
        String boardId,
        String epicId,
        @Nullable String fromListId,
        String toListId,
        @Nullable String moveBeforeId,
        @Nullable String moveAfterId,
        @Nullable Integer positionInList) {
    public GitLabEpicMoveListInput {
        requireNonNull(boardId, "boardId");
        requireNonNull(epicId, "epicId");
        requireNonNull(toListId, "toListId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("boardId", boardId)
                .value("epicId", epicId)
                .value("fromListId", fromListId)
                .value("toListId", toListId)
                .value("moveBeforeId", moveBeforeId)
                .value("moveAfterId", moveAfterId)
                .value("positionInList", positionInList)
                .build();
    }
}
