package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiSubscriptionsProjectDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiSubscriptionsProjectNamespaceDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiSubscriptionsProjectDetailsSelectorImpl implements GitLabCiSubscriptionsProjectDetailsSelector {

    private final Cursor cursor;

    GitLabCiSubscriptionsProjectDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R namespace(
            final Function<GitLabCiSubscriptionsProjectNamespaceDetailsSelector, R> selection) {
        return cursor.requiredObject(
                "namespace",
                child -> selection.apply(new GitLabCiSubscriptionsProjectNamespaceDetailsSelectorImpl(child)));
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
