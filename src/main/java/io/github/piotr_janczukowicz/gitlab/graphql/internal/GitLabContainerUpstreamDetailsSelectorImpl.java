package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryUpstreamWithRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamCacheEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamDetailsCacheEntriesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerUpstreamDetailsSelectorImpl implements GitLabContainerUpstreamDetailsSelector {

    private final Cursor cursor;

    GitLabContainerUpstreamDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cacheEntries(
            final Paging paging,
            final GitLabContainerUpstreamDetailsCacheEntriesFilter filter,
            final Function<GitLabContainerUpstreamCacheEntrySelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "cacheEntries",
                child -> selection.apply(new GitLabContainerUpstreamCacheEntrySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("search", "String", filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cacheEntries(
            final Paging paging, final Function<GitLabContainerUpstreamCacheEntrySelector, R> selection) {
        return cacheEntries(
                paging,
                GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public int cacheValidityHours() {
        return cursor.requiredScalar("cacheValidityHours", LeafType.INT);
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
    public int registriesCount() {
        return cursor.requiredScalar("registriesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> registryUpstreams(
            final Function<GitLabContainerRegistryUpstreamWithRegistrySelector, R> selection) {
        return cursor.requiredList(
                "registryUpstreams",
                child -> selection.apply(new GitLabContainerRegistryUpstreamWithRegistrySelectorImpl(child)));
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public @Nullable String username() {
        return cursor.scalar("username", LeafType.STRING);
    }
}
