package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleToUserAssignPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserMemberRoleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMemberRoleToUserAssignPayloadSelectorImpl implements GitLabMemberRoleToUserAssignPayloadSelector {

    private final Cursor cursor;

    GitLabMemberRoleToUserAssignPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R userMemberRole(
            final Function<GitLabUserMemberRoleSelector, R> selection) {
        return cursor.object("userMemberRole", child -> selection.apply(new GitLabUserMemberRoleSelectorImpl(child)));
    }
}
