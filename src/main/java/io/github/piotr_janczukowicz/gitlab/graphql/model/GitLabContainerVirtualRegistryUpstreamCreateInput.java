package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabContainerVirtualRegistryUpstreamCreateInput(
        @Nullable String clientMutationId, String registryId, String upstreamId) {
    public GitLabContainerVirtualRegistryUpstreamCreateInput {
        requireNonNull(registryId, "registryId");
        requireNonNull(upstreamId, "upstreamId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("registryId", registryId)
                .value("upstreamId", upstreamId)
                .build();
    }
}
