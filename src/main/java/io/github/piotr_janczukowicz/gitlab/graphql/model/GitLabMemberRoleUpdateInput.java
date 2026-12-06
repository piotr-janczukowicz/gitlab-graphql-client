package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMemberRoleUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable String name,
        @Nullable List<GitLabMemberRolePermission> permissions,
        String id) {
    public GitLabMemberRoleUpdateInput {
        permissions = ListUtils.copy(permissions);
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("name", name)
                .values("permissions", permissions, GitLabMemberRolePermission::value)
                .value("id", id)
                .build();
    }
}
