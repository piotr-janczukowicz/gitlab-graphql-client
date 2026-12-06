package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogMcpServerSetBlockInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String groupFullPath,
        @Nullable String projectFullPath,
        Boolean blocked) {
    public GitLabAiCatalogMcpServerSetBlockInput {
        requireNonNull(id, "id");
        requireNonNull(blocked, "blocked");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("groupFullPath", groupFullPath)
                .value("projectFullPath", projectFullPath)
                .value("blocked", blocked)
                .build();
    }
}
