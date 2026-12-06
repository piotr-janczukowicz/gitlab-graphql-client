package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIssueSetConfidentialInput(
        @Nullable String clientMutationId, String projectPath, String iid, Boolean confidential) {
    public GitLabIssueSetConfidentialInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        requireNonNull(confidential, "confidential");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("confidential", confidential)
                .build();
    }
}
