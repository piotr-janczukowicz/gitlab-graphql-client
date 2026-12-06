package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateRequirementInput(
        @Nullable String clientMutationId,
        @Nullable String title,
        @Nullable String description,
        String projectPath) {
    public GitLabCreateRequirementInput {
        requireNonNull(projectPath, "projectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("title", title)
                .value("description", description)
                .value("projectPath", projectPath)
                .build();
    }
}
