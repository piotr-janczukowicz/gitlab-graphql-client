package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabNamespaceCiCdSettingsUpdateInput(
        @Nullable String clientMutationId, @Nullable Boolean allowStaleRunnerPruning, String fullPath) {
    public GitLabNamespaceCiCdSettingsUpdateInput {
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("allowStaleRunnerPruning", allowStaleRunnerPruning)
                .value("fullPath", fullPath)
                .build();
    }
}
