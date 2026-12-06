package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabWorkspaceUpdateInput(@Nullable String clientMutationId, String id, String desiredState) {
    public GitLabWorkspaceUpdateInput {
        requireNonNull(id, "id");
        requireNonNull(desiredState, "desiredState");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("desiredState", desiredState)
                .build();
    }
}
