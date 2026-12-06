package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityTrainingUpdateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String providerId,
        Boolean isEnabled,
        @Nullable Boolean isPrimary) {
    public GitLabSecurityTrainingUpdateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(providerId, "providerId");
        requireNonNull(isEnabled, "isEnabled");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("providerId", providerId)
                .value("isEnabled", isEnabled)
                .value("isPrimary", isPrimary)
                .build();
    }
}
