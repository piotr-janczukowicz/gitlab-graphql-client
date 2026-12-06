package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabEnvironmentsCanaryIngressUpdateInput(
        @Nullable String clientMutationId, String id, Integer weight) {
    public GitLabEnvironmentsCanaryIngressUpdateInput {
        requireNonNull(id, "id");
        requireNonNull(weight, "weight");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("weight", weight)
                .build();
    }
}
