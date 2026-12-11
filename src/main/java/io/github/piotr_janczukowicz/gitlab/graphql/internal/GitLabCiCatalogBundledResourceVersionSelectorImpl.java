package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceVersionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogBundledResourceVersionSelectorImpl implements GitLabCiCatalogBundledResourceVersionSelector {

    private final Cursor cursor;

    GitLabCiCatalogBundledResourceVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> components(
            final Paging paging, final Function<GitLabCiCatalogBundledComponentSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "components",
                child -> selection.apply(new GitLabCiCatalogBundledComponentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String readmeHtml() {
        return cursor.scalar("readmeHtml", LeafType.STRING);
    }

    @Override
    public @Nullable Instant releasedAt() {
        return cursor.scalar("releasedAt", LeafType.INSTANT);
    }
}
