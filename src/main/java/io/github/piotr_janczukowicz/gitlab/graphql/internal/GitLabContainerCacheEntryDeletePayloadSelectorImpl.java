package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerCacheEntryDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamCacheEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerCacheEntryDeletePayloadSelectorImpl
        implements GitLabContainerCacheEntryDeletePayloadSelector {

    private final Cursor cursor;

    GitLabContainerCacheEntryDeletePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cacheEntry(
            final Function<GitLabContainerUpstreamCacheEntrySelector, R> selection) {
        return cursor.object(
                "cacheEntry", child -> selection.apply(new GitLabContainerUpstreamCacheEntrySelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
