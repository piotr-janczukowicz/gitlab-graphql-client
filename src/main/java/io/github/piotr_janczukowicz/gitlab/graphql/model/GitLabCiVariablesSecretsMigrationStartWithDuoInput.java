package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCiVariablesSecretsMigrationStartWithDuoInput(
        @Nullable String clientMutationId,
        String projectPath,
        List<GitLabCiVariablesSecretsMigrationVariableInput> variables,
        @Experimental @Nullable List<String> retryItemIds) {
    public GitLabCiVariablesSecretsMigrationStartWithDuoInput {
        requireNonNull(projectPath, "projectPath");
        variables = ListUtils.copyOf(variables, "variables");
        retryItemIds = ListUtils.copy(retryItemIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .values("variables", variables, GitLabCiVariablesSecretsMigrationVariableInput::toVariable)
                .value("retryItemIds", retryItemIds)
                .build();
    }
}
