package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabNamespaceSettingsUpdateInput(
        @Nullable String clientMutationId,
        String fullPath,
        @Nullable GitLabPipelineVariablesDefaultRoleType pipelineVariablesDefaultRole) {
    public GitLabNamespaceSettingsUpdateInput {
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value(
                        "pipelineVariablesDefaultRole",
                        pipelineVariablesDefaultRole,
                        GitLabPipelineVariablesDefaultRoleType::value)
                .build();
    }
}
