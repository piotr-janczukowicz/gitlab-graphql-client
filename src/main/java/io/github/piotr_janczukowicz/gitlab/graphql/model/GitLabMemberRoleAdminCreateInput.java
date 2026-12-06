package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMemberRoleAdminCreateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable String name,
        @Nullable List<GitLabMemberRoleAdminPermission> permissions) {
    public GitLabMemberRoleAdminCreateInput {
        permissions = ListUtils.copy(permissions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("name", name)
                .values("permissions", permissions, GitLabMemberRoleAdminPermission::value)
                .build();
    }
}
