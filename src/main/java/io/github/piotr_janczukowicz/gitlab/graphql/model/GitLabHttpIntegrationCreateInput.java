package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabHttpIntegrationCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String name,
        @Nullable GitLabAlertManagementIntegrationType type,
        Boolean active,
        @Nullable String payloadExample,
        @Nullable List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings) {
    public GitLabHttpIntegrationCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(name, "name");
        requireNonNull(active, "active");
        payloadAttributeMappings = ListUtils.copy(payloadAttributeMappings);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("name", name)
                .value("type", type, GitLabAlertManagementIntegrationType::value)
                .value("active", active)
                .value("payloadExample", payloadExample)
                .values(
                        "payloadAttributeMappings",
                        payloadAttributeMappings,
                        GitLabAlertManagementPayloadAlertFieldInput::toVariable)
                .build();
    }
}
