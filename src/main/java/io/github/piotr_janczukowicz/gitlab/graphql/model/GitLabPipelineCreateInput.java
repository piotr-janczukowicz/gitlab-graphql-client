package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabPipelineCreateInput(
        @Nullable String clientMutationId,
        @Experimental @Nullable Boolean async,
        String projectPath,
        String ref,
        @Nullable List<GitLabCiVariableInput> variables,
        @Experimental @Nullable List<GitLabCiInputsInput> inputs,
        @Nullable String mergeRequestIid) {
    public GitLabPipelineCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(ref, "ref");
        variables = ListUtils.copy(variables);
        inputs = ListUtils.copy(inputs);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("async", async)
                .value("projectPath", projectPath)
                .value("ref", ref)
                .values("variables", variables, GitLabCiVariableInput::toVariable)
                .values("inputs", inputs, GitLabCiInputsInput::toVariable)
                .value("mergeRequestIid", mergeRequestIid)
                .build();
    }
}
