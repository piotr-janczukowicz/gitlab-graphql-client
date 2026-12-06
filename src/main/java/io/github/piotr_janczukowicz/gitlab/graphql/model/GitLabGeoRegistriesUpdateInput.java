package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGeoRegistriesUpdateInput(
        @Nullable String clientMutationId, String registryId, GitLabGeoRegistryAction action) {
    public GitLabGeoRegistriesUpdateInput {
        requireNonNull(registryId, "registryId");
        requireNonNull(action, "action");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("registryId", registryId)
                .value("action", action, GitLabGeoRegistryAction::value)
                .build();
    }
}
