package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastSiteValidationCreateInput(
        @Nullable String clientMutationId,
        String fullPath,
        String dastSiteTokenId,
        String validationPath,
        @Nullable GitLabDastSiteValidationStrategyEnum strategy) {
    public GitLabDastSiteValidationCreateInput {
        requireNonNull(fullPath, "fullPath");
        requireNonNull(dastSiteTokenId, "dastSiteTokenId");
        requireNonNull(validationPath, "validationPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("dastSiteTokenId", dastSiteTokenId)
                .value("validationPath", validationPath)
                .value("strategy", strategy, GitLabDastSiteValidationStrategyEnum::value)
                .build();
    }
}
