package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDiffPositionInput(
        @Nullable String baseSha,
        String headSha,
        String startSha,
        GitLabDiffPathsInput paths,
        @Nullable Integer newLine,
        @Nullable Integer oldLine) {
    public GitLabDiffPositionInput {
        requireNonNull(headSha, "headSha");
        requireNonNull(startSha, "startSha");
        requireNonNull(paths, "paths");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("baseSha", baseSha)
                .value("headSha", headSha)
                .value("startSha", startSha)
                .value("paths", paths, GitLabDiffPathsInput::toVariable)
                .value("newLine", newLine)
                .value("oldLine", oldLine)
                .build();
    }
}
