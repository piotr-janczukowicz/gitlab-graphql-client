package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupProjectRequirementComplianceStatusInput(
        @Nullable String requirementId,
        @Nullable String frameworkId,
        @Nullable String projectId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("requirementId", requirementId)
                .value("frameworkId", frameworkId)
                .value("projectId", projectId)
                .build();
    }
}
