package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabPrometheusIntegrationCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        @Nullable GitLabAlertManagementIntegrationType type,
        Boolean active,
        @Nullable String payloadExample,
        @Nullable List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings,
        @Nullable String name,
        @Deprecated(since = "18.2") @Nullable String apiUrl) {
    public GitLabPrometheusIntegrationCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(active, "active");
        payloadAttributeMappings = ListUtils.copy(payloadAttributeMappings);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("type", type, GitLabAlertManagementIntegrationType::value)
                .value("active", active)
                .value("payloadExample", payloadExample)
                .values(
                        "payloadAttributeMappings",
                        payloadAttributeMappings,
                        GitLabAlertManagementPayloadAlertFieldInput::toVariable)
                .value("name", name)
                .value("apiUrl", apiUrl)
                .build();
    }
}
