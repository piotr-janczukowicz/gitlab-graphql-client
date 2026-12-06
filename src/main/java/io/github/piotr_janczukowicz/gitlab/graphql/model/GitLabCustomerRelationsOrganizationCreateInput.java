package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCustomerRelationsOrganizationCreateInput(
        @Nullable String clientMutationId,
        String groupId,
        String name,
        @Nullable Double defaultRate,
        @Nullable String description) {
    public GitLabCustomerRelationsOrganizationCreateInput {
        requireNonNull(groupId, "groupId");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupId", groupId)
                .value("name", name)
                .value("defaultRate", defaultRate)
                .value("description", description)
                .build();
    }
}
