package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSetLicenseConfigurationSourceInput(
        @Nullable String clientMutationId,
        String projectPath,
        GitLabSecurityPreferredLicenseSourceConfiguration source) {
    public GitLabSetLicenseConfigurationSourceInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(source, "source");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("source", source, GitLabSecurityPreferredLicenseSourceConfiguration::value)
                .build();
    }
}
