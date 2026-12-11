package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceVersionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceVersionsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogBundledResourceSelectorImpl implements GitLabCiCatalogBundledResourceSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabCiCatalogBundledResourceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String fullPath() {
        return cursor.scalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant latestReleasedAt() {
        return cursor.scalar("latestReleasedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String latestVersionName() {
        return cursor.scalar("latestVersionName", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String serverFqdn() {
        return cursor.scalar("serverFqdn", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitLabCiCatalogBundledResourceVersionsFilter filter,
            final Function<GitLabCiCatalogBundledResourceVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabCiCatalogBundledResourceVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("name", TYPE_STRING, filter.name()),
                Argument.of("search", TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabCiCatalogBundledResourceVersionSelector, R> selection) {
        return versions(
                paging,
                GitLabCiCatalogBundledResourceVersionsFilterBuilder.builder().build(),
                selection);
    }
}
