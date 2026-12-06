package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMlModelVersionEditInput(
        @Nullable String clientMutationId, String projectPath, String modelId, String version, String description) {
    public GitLabMlModelVersionEditInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(modelId, "modelId");
        requireNonNull(version, "version");
        requireNonNull(description, "description");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("modelId", modelId)
                .value("version", version)
                .value("description", description)
                .build();
    }
}
