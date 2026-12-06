package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSecurityExclusionUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable GitLabExclusionTypeEnum type,
        @Nullable GitLabExclusionScannerEnum scanner,
        @Nullable String value,
        @Nullable Boolean active,
        @Nullable String description) {
    public GitLabProjectSecurityExclusionUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("type", type, GitLabExclusionTypeEnum::value)
                .value("scanner", scanner, GitLabExclusionScannerEnum::value)
                .value("value", value)
                .value("active", active)
                .value("description", description)
                .build();
    }
}
