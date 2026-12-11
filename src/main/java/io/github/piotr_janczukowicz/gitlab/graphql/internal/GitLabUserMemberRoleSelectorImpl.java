package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserMemberRoleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserMemberRoleSelectorImpl implements GitLabUserMemberRoleSelector {

    private final Cursor cursor;

    GitLabUserMemberRoleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R adminRole(
            final Function<GitLabAdminMemberRoleSelector, R> selection) {
        return cursor.object("adminRole", child -> selection.apply(new GitLabAdminMemberRoleSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R memberRole(final Function<GitLabMemberRoleSelector, R> selection) {
        return cursor.object("memberRole", child -> selection.apply(new GitLabMemberRoleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
