package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabRefreshSecurityFindingTokenStatusInput(
        @Nullable String clientMutationId,
        String securityFindingUuid,
        @Nullable String projectPath) {
    public GitLabRefreshSecurityFindingTokenStatusInput {
        requireNonNull(securityFindingUuid, "securityFindingUuid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("securityFindingUuid", securityFindingUuid)
                .value("projectPath", projectPath)
                .build();
    }
}
