package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleLinkCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleLinkSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabLdapAdminRoleLinkCreatePayloadSelectorImpl implements GitLabLdapAdminRoleLinkCreatePayloadSelector {

    private final Cursor cursor;

    GitLabLdapAdminRoleLinkCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R ldapAdminRoleLink(
            final Function<GitLabLdapAdminRoleLinkSelector, R> selection) {
        return cursor.object(
                "ldapAdminRoleLink", child -> selection.apply(new GitLabLdapAdminRoleLinkSelectorImpl(child)));
    }
}
