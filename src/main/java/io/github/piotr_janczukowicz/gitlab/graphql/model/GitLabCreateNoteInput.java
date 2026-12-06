package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateNoteInput(
        @Nullable String clientMutationId,
        String noteableId,
        String body,
        @Nullable Boolean internal,
        @Nullable String discussionId,
        @Nullable String mergeRequestDiffHeadSha) {
    public GitLabCreateNoteInput {
        requireNonNull(noteableId, "noteableId");
        requireNonNull(body, "body");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("noteableId", noteableId)
                .value("body", body)
                .value("internal", internal)
                .value("discussionId", discussionId)
                .value("mergeRequestDiffHeadSha", mergeRequestDiffHeadSha)
                .build();
    }
}
