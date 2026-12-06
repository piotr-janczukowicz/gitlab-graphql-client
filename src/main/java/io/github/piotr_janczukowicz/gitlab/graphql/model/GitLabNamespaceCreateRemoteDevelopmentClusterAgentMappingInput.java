package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInput(
        @Nullable String clientMutationId, String clusterAgentId, String namespaceId) {
    public GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInput {
        requireNonNull(clusterAgentId, "clusterAgentId");
        requireNonNull(namespaceId, "namespaceId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("clusterAgentId", clusterAgentId)
                .value("namespaceId", namespaceId)
                .build();
    }
}
