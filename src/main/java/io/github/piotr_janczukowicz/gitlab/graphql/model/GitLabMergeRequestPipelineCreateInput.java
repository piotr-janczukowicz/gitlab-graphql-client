package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestPipelineCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Nullable List<GitLabCiVariableInput> variables,
        @Nullable List<GitLabCiInputsInput> inputs) {
    public GitLabMergeRequestPipelineCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        variables = ListUtils.copy(variables);
        inputs = ListUtils.copy(inputs);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .values("variables", variables, GitLabCiVariableInput::toVariable)
                .values("inputs", inputs, GitLabCiInputsInput::toVariable)
                .build();
    }
}
