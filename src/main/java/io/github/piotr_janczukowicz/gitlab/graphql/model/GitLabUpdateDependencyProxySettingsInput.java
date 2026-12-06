package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateDependencyProxySettingsInput(
        @Nullable String clientMutationId,
        String groupPath,
        @Nullable Boolean enabled,
        @Nullable String identity,
        @Nullable String secret) {
    public GitLabUpdateDependencyProxySettingsInput {
        requireNonNull(groupPath, "groupPath");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitLabUpdateDependencyProxySettingsInput[clientMutationId=" + clientMutationId + ", groupPath="
                + groupPath + ", enabled=" + enabled + ", identity=" + identity + ", secret=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("enabled", enabled)
                .value("identity", identity)
                .value("secret", secret)
                .build();
    }
}
