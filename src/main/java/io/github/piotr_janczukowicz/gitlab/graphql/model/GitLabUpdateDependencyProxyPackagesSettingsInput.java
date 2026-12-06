package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateDependencyProxyPackagesSettingsInput(
        @Nullable String clientMutationId,
        String projectPath,
        @Nullable Boolean enabled,
        @Nullable String mavenExternalRegistryUrl,
        @Nullable String mavenExternalRegistryUsername,
        @Experimental @Nullable String mavenExternalRegistryPassword) {
    public GitLabUpdateDependencyProxyPackagesSettingsInput {
        requireNonNull(projectPath, "projectPath");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code mavenExternalRegistryPassword} redacted
     */
    @Override
    public String toString() {
        return "GitLabUpdateDependencyProxyPackagesSettingsInput[clientMutationId=" + clientMutationId
                + ", projectPath=" + projectPath + ", enabled=" + enabled + ", mavenExternalRegistryUrl="
                + mavenExternalRegistryUrl + ", mavenExternalRegistryUsername=" + mavenExternalRegistryUsername
                + ", mavenExternalRegistryPassword=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("enabled", enabled)
                .value("mavenExternalRegistryUrl", mavenExternalRegistryUrl)
                .value("mavenExternalRegistryUsername", mavenExternalRegistryUsername)
                .value("mavenExternalRegistryPassword", mavenExternalRegistryPassword)
                .build();
    }
}
