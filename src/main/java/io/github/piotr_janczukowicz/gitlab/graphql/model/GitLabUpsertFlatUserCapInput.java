package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpsertFlatUserCapInput(
        @Nullable String clientMutationId,
        @Nullable String namespacePath,
        @Nullable Double flatUserCap,
        @Nullable Boolean flatUserCapEnabled,
        @Experimental @Nullable Double dailyCap,
        @Experimental @Nullable Boolean dailyCapEnabled,
        @Experimental @Nullable String organizationId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("flatUserCap", flatUserCap)
                .value("flatUserCapEnabled", flatUserCapEnabled)
                .value("dailyCap", dailyCap)
                .value("dailyCapEnabled", dailyCapEnabled)
                .value("organizationId", organizationId)
                .build();
    }
}
