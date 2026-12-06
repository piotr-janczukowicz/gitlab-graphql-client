package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabPipelineTriggerCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String description,
        @Nullable Instant expiresAt) {
    public GitLabPipelineTriggerCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(description, "description");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("description", description)
                .value("expiresAt", expiresAt, Object::toString)
                .build();
    }
}
