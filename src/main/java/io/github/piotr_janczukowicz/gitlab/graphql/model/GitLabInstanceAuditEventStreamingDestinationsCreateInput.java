package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabInstanceAuditEventStreamingDestinationsCreateInput(
        @Nullable String clientMutationId,
        GitLabJson config,
        @Nullable String name,
        String category,
        @Nullable String secretToken) {
    public GitLabInstanceAuditEventStreamingDestinationsCreateInput {
        requireNonNull(config, "config");
        requireNonNull(category, "category");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secretToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceAuditEventStreamingDestinationsCreateInput[clientMutationId=" + clientMutationId
                + ", config=" + config + ", name=" + name + ", category=" + category + ", secretToken=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("config", config)
                .value("name", name)
                .value("category", category)
                .value("secretToken", secretToken)
                .build();
    }
}
