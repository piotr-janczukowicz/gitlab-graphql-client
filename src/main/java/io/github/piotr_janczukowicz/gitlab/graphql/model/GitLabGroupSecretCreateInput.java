package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabGroupSecretCreateInput(
        @Nullable String clientMutationId,
        String groupPath,
        String name,
        @Nullable String description,
        String secret,
        String environment,
        Boolean isProtected,
        @Nullable Integer rotationIntervalDays) {
    public GitLabGroupSecretCreateInput {
        requireNonNull(groupPath, "groupPath");
        requireNonNull(name, "name");
        requireNonNull(secret, "secret");
        requireNonNull(environment, "environment");
        requireNonNull(isProtected, "isProtected");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupSecretCreateInput[clientMutationId=" + clientMutationId + ", groupPath=" + groupPath
                + ", name=" + name + ", description=" + description + ", secret=<redacted>, environment=" + environment
                + ", isProtected=" + isProtected + ", rotationIntervalDays=" + rotationIntervalDays + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("name", name)
                .value("description", description)
                .value("secret", secret)
                .value("environment", environment)
                .value("protected", isProtected)
                .value("rotationIntervalDays", rotationIntervalDays)
                .build();
    }
}
