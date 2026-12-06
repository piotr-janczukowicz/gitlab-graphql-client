package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabLabelCreateInput(
        @Nullable String clientMutationId,
        @Nullable String projectPath,
        @Nullable String groupPath,
        String title,
        @Nullable String description,
        @Nullable String color) {
    public GitLabLabelCreateInput {
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("groupPath", groupPath)
                .value("title", title)
                .value("description", description)
                .value("color", color)
                .build();
    }
}
