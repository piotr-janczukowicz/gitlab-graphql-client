package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabAuditEventsStreamingInstanceHeadersDestroyInput(
        @Nullable String clientMutationId, String headerId) {
    public GitLabAuditEventsStreamingInstanceHeadersDestroyInput {
        requireNonNull(headerId, "headerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("headerId", headerId)
                .build();
    }
}
