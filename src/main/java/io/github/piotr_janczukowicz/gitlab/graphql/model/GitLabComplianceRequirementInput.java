package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabComplianceRequirementInput(
        @Nullable String name,
        @Nullable String description,
        @Nullable List<GitLabComplianceRequirementsControlInput> complianceRequirementsControls) {
    public GitLabComplianceRequirementInput {
        complianceRequirementsControls = ListUtils.copy(complianceRequirementsControls);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("description", description)
                .values(
                        "complianceRequirementsControls",
                        complianceRequirementsControls,
                        GitLabComplianceRequirementsControlInput::toVariable)
                .build();
    }
}
