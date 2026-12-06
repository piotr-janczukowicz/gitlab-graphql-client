package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSetContainerScanningForRegistryInput(
        @Nullable String clientMutationId, String namespacePath, Boolean enable) {
    public GitLabSetContainerScanningForRegistryInput {
        requireNonNull(namespacePath, "namespacePath");
        requireNonNull(enable, "enable");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("enable", enable)
                .build();
    }
}
