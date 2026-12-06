package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabInstanceExternalAuditEventDestinationUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String destinationUrl,
        @Nullable String name,
        @Nullable Boolean active) {
    public GitLabInstanceExternalAuditEventDestinationUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("destinationUrl", destinationUrl)
                .value("name", name)
                .value("active", active)
                .build();
    }
}
