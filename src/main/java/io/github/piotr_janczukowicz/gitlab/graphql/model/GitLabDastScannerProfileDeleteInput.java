package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastScannerProfileDeleteInput(
        @Nullable String clientMutationId,
        @Deprecated(since = "14.5") @Nullable String fullPath,
        String id) {
    public GitLabDastScannerProfileDeleteInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("id", id)
                .build();
    }
}
