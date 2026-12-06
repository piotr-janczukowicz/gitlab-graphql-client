package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityAttributeInput(String name, String description, String color) {
    public GitLabSecurityAttributeInput {
        requireNonNull(name, "name");
        requireNonNull(description, "description");
        requireNonNull(color, "color");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("description", description)
                .value("color", color)
                .build();
    }
}
