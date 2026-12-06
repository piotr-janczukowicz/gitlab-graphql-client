package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMlModelVersionCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String modelId,
        @Nullable String version,
        @Nullable String description,
        @Nullable String candidateId) {
    public GitLabMlModelVersionCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(modelId, "modelId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("modelId", modelId)
                .value("version", version)
                .value("description", description)
                .value("candidateId", candidateId)
                .build();
    }
}
