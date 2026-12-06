package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabInstanceExternalAuditEventDestinationCreateInput(
        @Nullable String clientMutationId,
        String destinationUrl,
        @Nullable String name) {
    public GitLabInstanceExternalAuditEventDestinationCreateInput {
        requireNonNull(destinationUrl, "destinationUrl");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("destinationUrl", destinationUrl)
                .value("name", name)
                .build();
    }
}
