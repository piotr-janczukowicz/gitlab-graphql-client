package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityFindingDismissInput(
        @Nullable String clientMutationId,
        String uuid,
        @Nullable String comment,
        @Nullable GitLabVulnerabilityDismissalReason dismissalReason,
        @Nullable String projectPath) {
    public GitLabSecurityFindingDismissInput {
        requireNonNull(uuid, "uuid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("uuid", uuid)
                .value("comment", comment)
                .value("dismissalReason", dismissalReason, GitLabVulnerabilityDismissalReason::value)
                .value("projectPath", projectPath)
                .build();
    }
}
