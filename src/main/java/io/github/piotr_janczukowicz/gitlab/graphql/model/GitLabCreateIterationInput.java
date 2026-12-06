package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabCreateIterationInput(
        @Nullable String clientMutationId,
        @Nullable String projectPath,
        @Nullable String groupPath,
        @Nullable String iterationsCadenceId,
        @Nullable String title,
        @Nullable String description,
        @Nullable String startDate,
        @Nullable String dueDate) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("groupPath", groupPath)
                .value("iterationsCadenceId", iterationsCadenceId)
                .value("title", title)
                .value("description", description)
                .value("startDate", startDate)
                .value("dueDate", dueDate)
                .build();
    }
}
