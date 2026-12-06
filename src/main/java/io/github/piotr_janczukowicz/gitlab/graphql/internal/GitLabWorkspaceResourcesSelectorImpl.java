package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceQuotasSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceResourcesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkspaceResourcesSelectorImpl implements GitLabWorkspaceResourcesSelector {

    private final Cursor cursor;

    GitLabWorkspaceResourcesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R limits(final Function<GitLabResourceQuotasSelector, R> selection) {
        return cursor.object("limits", child -> selection.apply(new GitLabResourceQuotasSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R requests(
            final Function<GitLabResourceQuotasSelector, R> selection) {
        return cursor.object("requests", child -> selection.apply(new GitLabResourceQuotasSelectorImpl(child)));
    }
}
