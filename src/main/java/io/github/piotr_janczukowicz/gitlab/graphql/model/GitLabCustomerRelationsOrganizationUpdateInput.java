package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCustomerRelationsOrganizationUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable Double defaultRate,
        @Nullable String description,
        @Nullable Boolean active) {
    public GitLabCustomerRelationsOrganizationUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("defaultRate", defaultRate)
                .value("description", description)
                .value("active", active)
                .build();
    }
}
