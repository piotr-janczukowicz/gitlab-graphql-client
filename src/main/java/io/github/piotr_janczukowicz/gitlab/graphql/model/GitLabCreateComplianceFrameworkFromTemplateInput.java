package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCreateComplianceFrameworkFromTemplateInput(
        @Nullable String clientMutationId,
        String namespacePath,
        String templateId,
        @Nullable String name,
        @Nullable String description,
        @Nullable String color,
        @Nullable Boolean isDefault) {
    public GitLabCreateComplianceFrameworkFromTemplateInput {
        requireNonNull(namespacePath, "namespacePath");
        requireNonNull(templateId, "templateId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("templateId", templateId)
                .value("name", name)
                .value("description", description)
                .value("color", color)
                .value("default", isDefault)
                .build();
    }
}
