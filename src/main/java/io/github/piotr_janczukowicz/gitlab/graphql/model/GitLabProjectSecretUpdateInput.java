package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSecretUpdateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String name,
        @Nullable String description,
        @Nullable String secret,
        @Nullable String environment,
        @Nullable String branch,
        @Nullable Integer rotationIntervalDays,
        Integer metadataCas) {
    public GitLabProjectSecretUpdateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(name, "name");
        requireNonNull(metadataCas, "metadataCas");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectSecretUpdateInput[clientMutationId=" + clientMutationId + ", projectPath=" + projectPath
                + ", name=" + name + ", description=" + description + ", secret=<redacted>, environment=" + environment
                + ", branch=" + branch + ", rotationIntervalDays=" + rotationIntervalDays + ", metadataCas="
                + metadataCas + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("name", name)
                .value("description", description)
                .value("secret", secret)
                .value("environment", environment)
                .value("branch", branch)
                .value("rotationIntervalDays", rotationIntervalDays)
                .value("metadataCas", metadataCas)
                .build();
    }
}
