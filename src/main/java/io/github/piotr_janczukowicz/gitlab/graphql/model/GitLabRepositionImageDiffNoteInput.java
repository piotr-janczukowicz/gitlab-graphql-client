package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabRepositionImageDiffNoteInput(
        @Nullable String clientMutationId, String id, GitLabUpdateDiffImagePositionInput position) {
    public GitLabRepositionImageDiffNoteInput {
        requireNonNull(id, "id");
        requireNonNull(position, "position");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("position", position, GitLabUpdateDiffImagePositionInput::toVariable)
                .build();
    }
}
