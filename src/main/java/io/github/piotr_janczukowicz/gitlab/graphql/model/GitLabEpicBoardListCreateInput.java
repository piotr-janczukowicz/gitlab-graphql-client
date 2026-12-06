package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabEpicBoardListCreateInput(
        @Nullable String clientMutationId,
        @Nullable Boolean backlog,
        @Nullable String labelId,
        String boardId) {
    public GitLabEpicBoardListCreateInput {
        requireNonNull(boardId, "boardId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("backlog", backlog)
                .value("labelId", labelId)
                .value("boardId", boardId)
                .build();
    }
}
