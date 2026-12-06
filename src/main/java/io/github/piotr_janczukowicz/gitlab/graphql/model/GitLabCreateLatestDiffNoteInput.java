package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCreateLatestDiffNoteInput(
        @Nullable String clientMutationId,
        String body,
        @Nullable Boolean internal,
        String filePath,
        @Nullable Integer newLine,
        @Nullable Integer oldLine,
        @Nullable Integer endNewLine,
        @Nullable Integer endOldLine,
        String noteableId,
        String headSha) {
    public GitLabCreateLatestDiffNoteInput {
        requireNonNull(body, "body");
        requireNonNull(filePath, "filePath");
        requireNonNull(noteableId, "noteableId");
        requireNonNull(headSha, "headSha");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("body", body)
                .value("internal", internal)
                .value("filePath", filePath)
                .value("newLine", newLine)
                .value("oldLine", oldLine)
                .value("endNewLine", endNewLine)
                .value("endOldLine", endOldLine)
                .value("noteableId", noteableId)
                .value("headSha", headSha)
                .build();
    }
}
