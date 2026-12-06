package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCustomerRelationsContactCreateInput(
        @Nullable String clientMutationId,
        String groupId,
        @Nullable String organizationId,
        String firstName,
        String lastName,
        @Nullable String phone,
        @Nullable String email,
        @Nullable String description) {
    public GitLabCustomerRelationsContactCreateInput {
        requireNonNull(groupId, "groupId");
        requireNonNull(firstName, "firstName");
        requireNonNull(lastName, "lastName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupId", groupId)
                .value("organizationId", organizationId)
                .value("firstName", firstName)
                .value("lastName", lastName)
                .value("phone", phone)
                .value("email", email)
                .value("description", description)
                .build();
    }
}
