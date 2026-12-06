package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInput(
        @Nullable String clientMutationId,
        String destinationId,
        @Nullable String namespacePath) {
    public GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInput {
        requireNonNull(destinationId, "destinationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("destinationId", destinationId)
                .value("namespacePath", namespacePath)
                .build();
    }
}
