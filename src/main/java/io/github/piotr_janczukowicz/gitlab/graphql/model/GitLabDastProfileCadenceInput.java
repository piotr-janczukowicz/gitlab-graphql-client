package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastProfileCadenceInput(
        @Nullable GitLabDastProfileCadenceUnit unit,
        @Nullable Integer duration) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("unit", unit, GitLabDastProfileCadenceUnit::value)
                .value("duration", duration)
                .build();
    }
}
