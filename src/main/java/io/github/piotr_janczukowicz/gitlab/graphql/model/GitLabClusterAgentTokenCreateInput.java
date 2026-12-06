package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabClusterAgentTokenCreateInput(
        @Nullable String clientMutationId,
        String clusterAgentId,
        @Nullable String description,
        String name) {
    public GitLabClusterAgentTokenCreateInput {
        requireNonNull(clusterAgentId, "clusterAgentId");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("clusterAgentId", clusterAgentId)
                .value("description", description)
                .value("name", name)
                .build();
    }
}
