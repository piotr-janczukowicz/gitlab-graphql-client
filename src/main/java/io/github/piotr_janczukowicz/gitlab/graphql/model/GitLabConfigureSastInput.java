package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabConfigureSastInput(
        @Nullable String clientMutationId, String projectPath, GitLabSastCiConfigurationInput configuration) {
    public GitLabConfigureSastInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(configuration, "configuration");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("configuration", configuration, GitLabSastCiConfigurationInput::toVariable)
                .build();
    }
}
