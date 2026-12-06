package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabLdapAdminRoleLinkCreateInput(
        @Nullable String clientMutationId,
        String adminMemberRoleId,
        String provider,
        @Nullable String cn,
        @Nullable String filter) {
    public GitLabLdapAdminRoleLinkCreateInput {
        requireNonNull(adminMemberRoleId, "adminMemberRoleId");
        requireNonNull(provider, "provider");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("adminMemberRoleId", adminMemberRoleId)
                .value("provider", provider)
                .value("cn", cn)
                .value("filter", filter)
                .build();
    }
}
