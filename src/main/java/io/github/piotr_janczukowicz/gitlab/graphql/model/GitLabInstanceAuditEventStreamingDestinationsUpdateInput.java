package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabInstanceAuditEventStreamingDestinationsUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable GitLabJson config,
        @Nullable String name,
        @Nullable String category,
        @Nullable String secretToken,
        @Nullable Boolean active) {
    public GitLabInstanceAuditEventStreamingDestinationsUpdateInput {
        requireNonNull(id, "id");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secretToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceAuditEventStreamingDestinationsUpdateInput[clientMutationId=" + clientMutationId + ", id="
                + id + ", config=" + config + ", name=" + name + ", category=" + category
                + ", secretToken=<redacted>, active=" + active + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("config", config)
                .value("name", name)
                .value("category", category)
                .value("secretToken", secretToken)
                .value("active", active)
                .build();
    }
}
