package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateImageDiffNoteInput(
        @Nullable String clientMutationId,
        String noteableId,
        String body,
        @Nullable Boolean internal,
        GitLabDiffImagePositionInput position) {
    public GitLabCreateImageDiffNoteInput {
        requireNonNull(noteableId, "noteableId");
        requireNonNull(body, "body");
        requireNonNull(position, "position");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("noteableId", noteableId)
                .value("body", body)
                .value("internal", internal)
                .value("position", position, GitLabDiffImagePositionInput::toVariable)
                .build();
    }
}
