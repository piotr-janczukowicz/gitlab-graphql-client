package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabPipelineScheduleCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String description,
        String cron,
        @Nullable String cronTimezone,
        String ref,
        @Nullable Boolean active,
        @Nullable List<GitLabPipelineScheduleVariableInput> variables,
        @Experimental @Nullable List<GitLabCiInputsInput> inputs) {
    public GitLabPipelineScheduleCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(description, "description");
        requireNonNull(cron, "cron");
        requireNonNull(ref, "ref");
        variables = ListUtils.copy(variables);
        inputs = ListUtils.copy(inputs);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("description", description)
                .value("cron", cron)
                .value("cronTimezone", cronTimezone)
                .value("ref", ref)
                .value("active", active)
                .values("variables", variables, GitLabPipelineScheduleVariableInput::toVariable)
                .values("inputs", inputs, GitLabCiInputsInput::toVariable)
                .build();
    }
}
