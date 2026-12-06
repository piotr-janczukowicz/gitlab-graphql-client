package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryUpstreamWithUpstreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRegistryDetailsSelectorImpl implements GitLabContainerRegistryDetailsSelector {

    private final Cursor cursor;

    GitLabContainerRegistryDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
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
    public <R extends @Nullable Object> List<R> registryUpstreams(
            final Function<GitLabContainerRegistryUpstreamWithUpstreamSelector, R> selection) {
        return cursor.requiredList(
                "registryUpstreams",
                child -> selection.apply(new GitLabContainerRegistryUpstreamWithUpstreamSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
