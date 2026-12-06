package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallScheduleCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String name,
        @Nullable String description,
        String timezone) {
    public GitLabOncallScheduleCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(name, "name");
        requireNonNull(timezone, "timezone");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("name", name)
                .value("description", description)
                .value("timezone", timezone)
                .build();
    }
}
