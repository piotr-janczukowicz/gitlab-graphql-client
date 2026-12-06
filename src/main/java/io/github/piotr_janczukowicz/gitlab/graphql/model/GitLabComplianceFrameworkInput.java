package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabComplianceFrameworkInput(
        @Nullable String name,
        @Nullable String description,
        @Nullable String color,
        @Nullable Boolean isDefault,
        @Deprecated(since = "17.4") @Nullable String pipelineConfigurationFullPath,
        @Nullable GitLabComplianceFrameworkProjectInput projects) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("description", description)
                .value("color", color)
                .value("default", isDefault)
                .value("pipelineConfigurationFullPath", pipelineConfigurationFullPath)
                .value("projects", projects, GitLabComplianceFrameworkProjectInput::toVariable)
                .build();
    }
}
