package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSetPagesUseUniqueDomainInput(@Nullable String clientMutationId, Boolean value, String projectPath) {
    public GitLabSetPagesUseUniqueDomainInput {
        requireNonNull(value, "value");
        requireNonNull(projectPath, "projectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("value", value)
                .value("projectPath", projectPath)
                .build();
    }
}
