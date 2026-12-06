package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabTodoCreateInput(
        @Nullable String clientMutationId,
        String targetId,
        @Experimental @Nullable String noteId) {
    public GitLabTodoCreateInput {
        requireNonNull(targetId, "targetId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("targetId", targetId)
                .value("noteId", noteId)
                .build();
    }
}
