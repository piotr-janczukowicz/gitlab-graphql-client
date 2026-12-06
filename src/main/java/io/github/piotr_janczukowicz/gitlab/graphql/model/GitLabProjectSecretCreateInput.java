package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSecretCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String name,
        @Nullable String description,
        String secret,
        String environment,
        String branch,
        @Nullable Integer rotationIntervalDays) {
    public GitLabProjectSecretCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(name, "name");
        requireNonNull(secret, "secret");
        requireNonNull(environment, "environment");
        requireNonNull(branch, "branch");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectSecretCreateInput[clientMutationId=" + clientMutationId + ", projectPath=" + projectPath
                + ", name=" + name + ", description=" + description + ", secret=<redacted>, environment=" + environment
                + ", branch=" + branch + ", rotationIntervalDays=" + rotationIntervalDays + "]";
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
                .build();
    }
}
