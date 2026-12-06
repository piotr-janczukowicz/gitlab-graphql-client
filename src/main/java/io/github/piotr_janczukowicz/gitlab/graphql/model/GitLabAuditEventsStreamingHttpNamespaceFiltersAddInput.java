package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabAuditEventsStreamingHttpNamespaceFiltersAddInput(
        @Nullable String clientMutationId,
        String destinationId,
        @Nullable String groupPath,
        @Nullable String projectPath) {
    public GitLabAuditEventsStreamingHttpNamespaceFiltersAddInput {
        requireNonNull(destinationId, "destinationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("destinationId", destinationId)
                .value("groupPath", groupPath)
                .value("projectPath", projectPath)
                .build();
    }
}
