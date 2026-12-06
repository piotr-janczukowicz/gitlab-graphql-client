package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleAdminDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMemberRoleAdminDeletePayloadSelectorImpl implements GitLabMemberRoleAdminDeletePayloadSelector {

    private final Cursor cursor;

    GitLabMemberRoleAdminDeletePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R memberRole(final Function<GitLabMemberRoleSelector, R> selection) {
        return cursor.object("memberRole", child -> selection.apply(new GitLabMemberRoleSelectorImpl(child)));
    }
}
