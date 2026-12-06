package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryUpstreamWithUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRegistryUpstreamWithUpstreamSelectorImpl
        implements GitLabContainerRegistryUpstreamWithUpstreamSelector {

    private final Cursor cursor;

    GitLabContainerRegistryUpstreamWithUpstreamSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R upstream(final Function<GitLabContainerUpstreamSelector, R> selection) {
        return cursor.requiredObject(
                "upstream", child -> selection.apply(new GitLabContainerUpstreamSelectorImpl(child)));
    }
}
