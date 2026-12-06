package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabApproveDeploymentInput(
        @Nullable String clientMutationId,
        String id,
        GitLabDeploymentsApprovalStatus status,
        @Nullable String comment,
        @Nullable String representedAs) {
    public GitLabApproveDeploymentInput {
        requireNonNull(id, "id");
        requireNonNull(status, "status");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("status", status, GitLabDeploymentsApprovalStatus::value)
                .value("comment", comment)
                .value("representedAs", representedAs)
                .build();
    }
}
