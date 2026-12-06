package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationUserCreateInput(
        @Nullable String clientMutationId,
        String organizationId,
        String username,
        GitLabOrganizationUserType userType) {
    public GitLabOrganizationUserCreateInput {
        requireNonNull(organizationId, "organizationId");
        requireNonNull(username, "username");
        requireNonNull(userType, "userType");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("username", username)
                .value("userType", userType, GitLabOrganizationUserType::value)
                .build();
    }
}
