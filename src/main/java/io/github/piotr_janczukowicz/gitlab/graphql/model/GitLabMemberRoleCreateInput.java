package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMemberRoleCreateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable String name,
        @Nullable List<GitLabMemberRolePermission> permissions,
        GitLabMemberRolesAccessLevel baseAccessLevel,
        @Nullable String groupPath) {
    public GitLabMemberRoleCreateInput {
        permissions = ListUtils.copy(permissions);
        requireNonNull(baseAccessLevel, "baseAccessLevel");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("name", name)
                .values("permissions", permissions, GitLabMemberRolePermission::value)
                .value("baseAccessLevel", baseAccessLevel, GitLabMemberRolesAccessLevel::value)
                .value("groupPath", groupPath)
                .build();
    }
}
