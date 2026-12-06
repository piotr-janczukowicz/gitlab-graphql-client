package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateIterationInput(
        @Nullable String clientMutationId,
        String groupPath,
        String id,
        @Nullable String title,
        @Nullable String description,
        @Nullable String startDate,
        @Nullable String dueDate) {
    public GitLabUpdateIterationInput {
        requireNonNull(groupPath, "groupPath");
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("id", id)
                .value("title", title)
                .value("description", description)
                .value("startDate", startDate)
                .value("dueDate", dueDate)
                .build();
    }
}
