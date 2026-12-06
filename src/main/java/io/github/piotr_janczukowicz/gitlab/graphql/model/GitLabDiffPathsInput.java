package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDiffPathsInput(
        @Nullable String newPath, @Nullable String oldPath) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("newPath", newPath)
                .value("oldPath", oldPath)
                .build();
    }
}
