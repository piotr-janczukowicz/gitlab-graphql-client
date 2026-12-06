package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIssueMoveListInput(
        @Nullable String clientMutationId,
        String boardId,
        String projectPath,
        String iid,
        @Nullable String fromListId,
        @Nullable String toListId,
        @Nullable String moveBeforeId,
        @Nullable String moveAfterId,
        @Nullable Integer positionInList,
        @Deprecated(since = "17.5") @Nullable OptionalNull<String> epicId) {
    public GitLabIssueMoveListInput {
        requireNonNull(boardId, "boardId");
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("boardId", boardId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("fromListId", fromListId)
                .value("toListId", toListId)
                .value("moveBeforeId", moveBeforeId)
                .value("moveAfterId", moveAfterId)
                .value("positionInList", positionInList)
                .clearable("epicId", epicId)
                .build();
    }
}
