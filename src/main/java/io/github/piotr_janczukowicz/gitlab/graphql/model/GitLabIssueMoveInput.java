package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIssueMoveInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        String targetProjectPath,
        @Nullable String targetWorkItemTypeId) {
    public GitLabIssueMoveInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        requireNonNull(targetProjectPath, "targetProjectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("targetProjectPath", targetProjectPath)
                .value("targetWorkItemTypeId", targetWorkItemTypeId)
                .build();
    }
}
