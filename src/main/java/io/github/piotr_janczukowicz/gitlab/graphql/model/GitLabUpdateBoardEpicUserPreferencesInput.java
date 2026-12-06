package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabUpdateBoardEpicUserPreferencesInput(
        @Nullable String clientMutationId, String boardId, String epicId, Boolean collapsed) {
    public GitLabUpdateBoardEpicUserPreferencesInput {
        requireNonNull(boardId, "boardId");
        requireNonNull(epicId, "epicId");
        requireNonNull(collapsed, "collapsed");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("boardId", boardId)
                .value("epicId", epicId)
                .value("collapsed", collapsed)
                .build();
    }
}
