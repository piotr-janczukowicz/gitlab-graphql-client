package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSetLockedInput(
        @Nullable String clientMutationId, String projectPath, String filePath, Boolean lock) {
    public GitLabProjectSetLockedInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(filePath, "filePath");
        requireNonNull(lock, "lock");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("filePath", filePath)
                .value("lock", lock)
                .build();
    }
}
