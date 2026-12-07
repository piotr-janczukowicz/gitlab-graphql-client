package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSpendProfileUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String namespacePath,
        @Nullable String organizationId,
        String id,
        @Nullable String name,
        @Nullable OptionalNull<Double> sharedCap,
        @Nullable Boolean sharedCapEnabled) {
    public GitLabSpendProfileUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("organizationId", organizationId)
                .value("id", id)
                .value("name", name)
                .clearable("sharedCap", sharedCap)
                .value("sharedCapEnabled", sharedCapEnabled)
                .build();
    }
}
