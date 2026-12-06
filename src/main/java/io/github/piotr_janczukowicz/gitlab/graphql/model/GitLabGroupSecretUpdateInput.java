package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabGroupSecretUpdateInput(
        @Nullable String clientMutationId,
        String groupPath,
        String name,
        @Nullable String description,
        @Nullable String secret,
        @Nullable String environment,
        @Nullable Boolean isProtected,
        @Nullable Integer rotationIntervalDays,
        Integer metadataCas) {
    public GitLabGroupSecretUpdateInput {
        requireNonNull(groupPath, "groupPath");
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
        return "GitLabGroupSecretUpdateInput[clientMutationId=" + clientMutationId + ", groupPath=" + groupPath
                + ", name=" + name + ", description=" + description + ", secret=<redacted>, environment=" + environment
                + ", isProtected=" + isProtected + ", rotationIntervalDays=" + rotationIntervalDays + ", metadataCas="
                + metadataCas + "]";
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
                .value("metadataCas", metadataCas)
                .build();
    }
}
