package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDesignManagementMoveInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String previous,
        @Nullable String next) {
    public GitLabDesignManagementMoveInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("previous", previous)
                .value("next", next)
                .build();
    }
}
