package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateAlertStatusInput(
        @Nullable String clientMutationId, String projectPath, String iid, GitLabAlertManagementStatus status) {
    public GitLabUpdateAlertStatusInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        requireNonNull(status, "status");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("status", status, GitLabAlertManagementStatus::value)
                .build();
    }
}
