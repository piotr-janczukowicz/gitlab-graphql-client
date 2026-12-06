package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabBoardEpicCreateInput(
        @Nullable String clientMutationId, String groupPath, String boardId, String listId, String title) {
    public GitLabBoardEpicCreateInput {
        requireNonNull(groupPath, "groupPath");
        requireNonNull(boardId, "boardId");
        requireNonNull(listId, "listId");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("boardId", boardId)
                .value("listId", listId)
                .value("title", title)
                .build();
    }
}
