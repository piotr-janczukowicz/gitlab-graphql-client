package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCiInputsInput(
        String name, GitLabCiInputsValue value, @Nullable Boolean destroy) {
    public GitLabCiInputsInput {
        requireNonNull(name, "name");
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("value", value)
                .value("destroy", destroy)
                .build();
    }
}
