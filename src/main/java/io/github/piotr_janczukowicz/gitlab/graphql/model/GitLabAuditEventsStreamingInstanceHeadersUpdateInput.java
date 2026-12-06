package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabAuditEventsStreamingInstanceHeadersUpdateInput(
        @Nullable String clientMutationId,
        String headerId,
        @Nullable String key,
        @Nullable String value,
        @Nullable Boolean active) {
    public GitLabAuditEventsStreamingInstanceHeadersUpdateInput {
        requireNonNull(headerId, "headerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("headerId", headerId)
                .value("key", key)
                .value("value", value)
                .value("active", active)
                .build();
    }
}
