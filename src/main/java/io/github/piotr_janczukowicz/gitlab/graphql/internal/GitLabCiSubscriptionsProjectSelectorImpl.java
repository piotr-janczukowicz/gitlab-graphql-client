package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiSubscriptionsProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiSubscriptionsProjectSelectorImpl implements GitLabCiSubscriptionsProjectSelector {

    private final Cursor cursor;

    GitLabCiSubscriptionsProjectSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R downstreamProject(
            final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("downstreamProject", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R upstreamProject(
            final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("upstreamProject", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }
}
