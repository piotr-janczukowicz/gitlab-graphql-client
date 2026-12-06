package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabUpdateEpicBoardListInput(
        @Nullable String clientMutationId,
        @Nullable Integer position,
        @Nullable Boolean collapsed,
        String listId) {
    public GitLabUpdateEpicBoardListInput {
        requireNonNull(listId, "listId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("position", position)
                .value("collapsed", collapsed)
                .value("listId", listId)
                .build();
    }
}
