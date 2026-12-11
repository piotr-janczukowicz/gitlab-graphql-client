package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityFindingRevertToDetectedInput(
        @Nullable String clientMutationId,
        String uuid,
        @Nullable String comment,
        @Nullable String projectPath) {
    public GitLabSecurityFindingRevertToDetectedInput {
        requireNonNull(uuid, "uuid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("uuid", uuid)
                .value("comment", comment)
                .value("projectPath", projectPath)
                .build();
    }
}
