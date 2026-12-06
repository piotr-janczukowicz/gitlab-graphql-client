package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCreateComplianceRequirementsControlInput(
        @Nullable String clientMutationId,
        String complianceRequirementId,
        GitLabComplianceRequirementsControlInput params) {
    public GitLabCreateComplianceRequirementsControlInput {
        requireNonNull(complianceRequirementId, "complianceRequirementId");
        requireNonNull(params, "params");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("complianceRequirementId", complianceRequirementId)
                .value("params", params, GitLabComplianceRequirementsControlInput::toVariable)
                .build();
    }
}
