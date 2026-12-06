package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabTagCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String name,
        String ref,
        @Nullable String message) {
    public GitLabTagCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(name, "name");
        requireNonNull(ref, "ref");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("name", name)
                .value("ref", ref)
                .value("message", message)
                .build();
    }
}
