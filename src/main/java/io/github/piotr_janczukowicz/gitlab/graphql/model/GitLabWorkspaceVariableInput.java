package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabWorkspaceVariableInput(
        String key,
        @Deprecated(since = "17.9") @Nullable GitLabWorkspaceVariableInputType type,
        String value,
        @Nullable GitLabWorkspaceVariableType variableType) {
    public GitLabWorkspaceVariableInput {
        requireNonNull(key, "key");
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("key", key)
                .value("type", type, GitLabWorkspaceVariableInputType::value)
                .value("value", value)
                .value("variableType", variableType, GitLabWorkspaceVariableType::value)
                .build();
    }
}
