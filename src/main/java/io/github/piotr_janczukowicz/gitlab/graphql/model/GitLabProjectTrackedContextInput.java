package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectTrackedContextInput(String name, GitLabProjectTrackedContext type) {
    public GitLabProjectTrackedContextInput {
        requireNonNull(name, "name");
        requireNonNull(type, "type");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("type", type, GitLabProjectTrackedContext::value)
                .build();
    }
}
