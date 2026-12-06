package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationCreateClusterAgentMappingInput(
        @Nullable String clientMutationId, String clusterAgentId, String organizationId) {
    public GitLabOrganizationCreateClusterAgentMappingInput {
        requireNonNull(clusterAgentId, "clusterAgentId");
        requireNonNull(organizationId, "organizationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("clusterAgentId", clusterAgentId)
                .value("organizationId", organizationId)
                .build();
    }
}
