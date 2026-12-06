package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateComplianceRequirementInput(
        @Nullable String clientMutationId,
        String id,
        GitLabComplianceRequirementInput params,
        @Nullable List<GitLabComplianceRequirementsControlInput> controls) {
    public GitLabUpdateComplianceRequirementInput {
        requireNonNull(id, "id");
        requireNonNull(params, "params");
        controls = ListUtils.copy(controls);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("params", params, GitLabComplianceRequirementInput::toVariable)
                .values("controls", controls, GitLabComplianceRequirementsControlInput::toVariable)
                .build();
    }
}
