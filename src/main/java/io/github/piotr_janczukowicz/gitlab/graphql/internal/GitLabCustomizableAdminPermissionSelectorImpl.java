package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableAdminPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleAdminPermission;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabCustomizableAdminPermissionSelectorImpl implements GitLabCustomizableAdminPermissionSelector {

    private final Cursor cursor;

    GitLabCustomizableAdminPermissionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public List<GitLabMemberRoleAdminPermission> requirements() {
        return cursor.scalarList(
                "requirements",
                LeafType.ofEnum(GitLabMemberRoleAdminPermission::of, GitLabMemberRoleAdminPermission.READ_ADMIN_CICD));
    }

    @Override
    public GitLabMemberRoleAdminPermission value() {
        return cursor.requiredScalar(
                "value",
                LeafType.ofEnum(GitLabMemberRoleAdminPermission::of, GitLabMemberRoleAdminPermission.READ_ADMIN_CICD));
    }
}
