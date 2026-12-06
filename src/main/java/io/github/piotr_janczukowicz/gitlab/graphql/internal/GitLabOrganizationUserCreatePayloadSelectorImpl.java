package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrganizationUserCreatePayloadSelectorImpl implements GitLabOrganizationUserCreatePayloadSelector {

    private final Cursor cursor;

    GitLabOrganizationUserCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R organizationUser(
            final Function<GitLabOrganizationUserSelector, R> selection) {
        return cursor.object(
                "organizationUser", child -> selection.apply(new GitLabOrganizationUserSelectorImpl(child)));
    }
}
