package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSecretCreateFromLeakedTokenInput(
        @Nullable String clientMutationId,
        String vulnerabilityId,
        String name,
        @Nullable String description) {
    public GitLabProjectSecretCreateFromLeakedTokenInput {
        requireNonNull(vulnerabilityId, "vulnerabilityId");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("vulnerabilityId", vulnerabilityId)
                .value("name", name)
                .value("description", description)
                .build();
    }
}
