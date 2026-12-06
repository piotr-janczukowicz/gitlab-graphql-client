package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabVirtualRegistriesCleanupPolicyUpsertInput(
        @Nullable String clientMutationId,
        String fullPath,
        @Nullable Boolean enabled,
        @Nullable Integer keepNDaysAfterDownload,
        @Nullable Integer cadence,
        @Nullable Boolean notifyOnSuccess,
        @Nullable Boolean notifyOnFailure) {
    public GitLabVirtualRegistriesCleanupPolicyUpsertInput {
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("enabled", enabled)
                .value("keepNDaysAfterDownload", keepNDaysAfterDownload)
                .value("cadence", cadence)
                .value("notifyOnSuccess", notifyOnSuccess)
                .value("notifyOnFailure", notifyOnFailure)
                .build();
    }
}
