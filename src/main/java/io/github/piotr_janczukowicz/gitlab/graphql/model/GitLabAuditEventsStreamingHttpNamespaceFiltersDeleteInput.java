package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInput(
        @Nullable String clientMutationId, String namespaceFilterId) {
    public GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInput {
        requireNonNull(namespaceFilterId, "namespaceFilterId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespaceFilterId", namespaceFilterId)
                .build();
    }
}
