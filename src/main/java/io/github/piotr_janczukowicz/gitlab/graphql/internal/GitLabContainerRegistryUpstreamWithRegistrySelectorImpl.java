package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryUpstreamWithRegistrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRegistryUpstreamWithRegistrySelectorImpl
        implements GitLabContainerRegistryUpstreamWithRegistrySelector {

    private final Cursor cursor;

    GitLabContainerRegistryUpstreamWithRegistrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int position() {
        return cursor.requiredScalar("position", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R registry(final Function<GitLabContainerRegistrySelector, R> selection) {
        return cursor.requiredObject(
                "registry", child -> selection.apply(new GitLabContainerRegistrySelectorImpl(child)));
    }
}
