package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabHttpIntegrationUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable Boolean active,
        @Nullable String payloadExample,
        @Nullable List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings) {
    public GitLabHttpIntegrationUpdateInput {
        requireNonNull(id, "id");
        payloadAttributeMappings = ListUtils.copy(payloadAttributeMappings);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("active", active)
                .value("payloadExample", payloadExample)
                .values(
                        "payloadAttributeMappings",
                        payloadAttributeMappings,
                        GitLabAlertManagementPayloadAlertFieldInput::toVariable)
                .build();
    }
}
