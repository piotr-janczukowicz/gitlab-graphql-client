package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastSiteValidationRevokeInput(
        @Nullable String clientMutationId, String fullPath, String normalizedTargetUrl) {
    public GitLabDastSiteValidationRevokeInput {
        requireNonNull(fullPath, "fullPath");
        requireNonNull(normalizedTargetUrl, "normalizedTargetUrl");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("normalizedTargetUrl", normalizedTargetUrl)
                .build();
    }
}
