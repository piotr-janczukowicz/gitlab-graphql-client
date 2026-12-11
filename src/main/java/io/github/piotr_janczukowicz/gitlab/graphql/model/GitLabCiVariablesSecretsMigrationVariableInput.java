package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCiVariablesSecretsMigrationVariableInput(
        String variableId, String secretName, @Nullable String branch) {
    public GitLabCiVariablesSecretsMigrationVariableInput {
        requireNonNull(variableId, "variableId");
        requireNonNull(secretName, "secretName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("variableId", variableId)
                .value("secretName", secretName)
                .value("branch", branch)
                .build();
    }
}
