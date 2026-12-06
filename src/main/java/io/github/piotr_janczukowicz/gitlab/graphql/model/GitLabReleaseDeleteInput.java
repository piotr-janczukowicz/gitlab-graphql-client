package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabReleaseDeleteInput(@Nullable String clientMutationId, String projectPath, String tagName) {
    public GitLabReleaseDeleteInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(tagName, "tagName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("tagName", tagName)
                .build();
    }
}
