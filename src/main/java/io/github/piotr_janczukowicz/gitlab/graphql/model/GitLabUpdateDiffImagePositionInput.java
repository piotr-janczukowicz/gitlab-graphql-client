package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateDiffImagePositionInput(
        @Nullable Integer x,
        @Nullable Integer y,
        @Nullable Integer width,
        @Nullable Integer height) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("x", x)
                .value("y", y)
                .value("width", width)
                .value("height", height)
                .build();
    }
}
