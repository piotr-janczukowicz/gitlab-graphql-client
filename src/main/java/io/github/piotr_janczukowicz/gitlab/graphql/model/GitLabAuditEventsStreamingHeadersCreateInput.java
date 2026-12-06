package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabAuditEventsStreamingHeadersCreateInput(
        @Nullable String clientMutationId,
        String key,
        String value,
        String destinationId,
        @Nullable Boolean active) {
    public GitLabAuditEventsStreamingHeadersCreateInput {
        requireNonNull(key, "key");
        requireNonNull(value, "value");
        requireNonNull(destinationId, "destinationId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("key", key)
                .value("value", value)
                .value("destinationId", destinationId)
                .value("active", active)
                .build();
    }
}
