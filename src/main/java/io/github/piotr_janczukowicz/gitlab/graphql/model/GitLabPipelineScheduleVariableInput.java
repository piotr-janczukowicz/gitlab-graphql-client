package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabPipelineScheduleVariableInput(
        @Nullable String id,
        String key,
        String value,
        GitLabCiVariableType variableType,
        @Nullable Boolean destroy) {
    public GitLabPipelineScheduleVariableInput {
        requireNonNull(key, "key");
        requireNonNull(value, "value");
        requireNonNull(variableType, "variableType");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("key", key)
                .value("value", value)
                .value("variableType", variableType, GitLabCiVariableType::value)
                .value("destroy", destroy)
                .build();
    }
}
