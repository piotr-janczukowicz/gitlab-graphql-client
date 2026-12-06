package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateProjectComplianceViolationInput(
        @Nullable String clientMutationId, String id, GitLabComplianceViolationStatus status) {
    public GitLabUpdateProjectComplianceViolationInput {
        requireNonNull(id, "id");
        requireNonNull(status, "status");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("status", status, GitLabComplianceViolationStatus::value)
                .build();
    }
}
