package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastOnDemandScanCreateInput(
        @Nullable String clientMutationId,
        String fullPath,
        String dastSiteProfileId,
        @Nullable String dastScannerProfileId) {
    public GitLabDastOnDemandScanCreateInput {
        requireNonNull(fullPath, "fullPath");
        requireNonNull(dastSiteProfileId, "dastSiteProfileId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("dastSiteProfileId", dastSiteProfileId)
                .value("dastScannerProfileId", dastScannerProfileId)
                .build();
    }
}
