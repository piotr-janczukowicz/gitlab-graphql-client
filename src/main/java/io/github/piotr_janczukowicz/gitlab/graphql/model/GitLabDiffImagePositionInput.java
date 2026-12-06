package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDiffImagePositionInput(
        @Nullable String baseSha,
        String headSha,
        String startSha,
        GitLabDiffPathsInput paths,
        Integer height,
        Integer width,
        Integer x,
        Integer y) {
    public GitLabDiffImagePositionInput {
        requireNonNull(headSha, "headSha");
        requireNonNull(startSha, "startSha");
        requireNonNull(paths, "paths");
        requireNonNull(height, "height");
        requireNonNull(width, "width");
        requireNonNull(x, "x");
        requireNonNull(y, "y");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("baseSha", baseSha)
                .value("headSha", headSha)
                .value("startSha", startSha)
                .value("paths", paths, GitLabDiffPathsInput::toVariable)
                .value("height", height)
                .value("width", width)
                .value("x", x)
                .value("y", y)
                .build();
    }
}
