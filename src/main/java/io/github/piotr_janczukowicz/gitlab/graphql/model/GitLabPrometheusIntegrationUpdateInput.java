package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabPrometheusIntegrationUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String name,
        @Nullable Boolean active,
        @Nullable String payloadExample,
        @Nullable List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings,
        String id,
        @Deprecated(since = "18.2") @Nullable String apiUrl) {
    public GitLabPrometheusIntegrationUpdateInput {
        payloadAttributeMappings = ListUtils.copy(payloadAttributeMappings);
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("active", active)
                .value("payloadExample", payloadExample)
                .values(
                        "payloadAttributeMappings",
                        payloadAttributeMappings,
                        GitLabAlertManagementPayloadAlertFieldInput::toVariable)
                .value("id", id)
                .value("apiUrl", apiUrl)
                .build();
    }
}
