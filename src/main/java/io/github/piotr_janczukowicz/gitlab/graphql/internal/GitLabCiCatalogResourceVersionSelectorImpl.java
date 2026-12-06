package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceSemverSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogResourceVersionSelectorImpl implements GitLabCiCatalogResourceVersionSelector {

    private final Cursor cursor;

    GitLabCiCatalogResourceVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitLabCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitLabCommitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> components(
            final Paging paging, final Function<GitLabCiCatalogResourceComponentSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "components",
                child -> selection.apply(new GitLabCiCatalogResourceComponentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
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
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String readme() {
        return cursor.scalar("readme", LeafType.STRING);
    }

    @Override
    public @Nullable String readmeHtml() {
        return cursor.scalar("readmeHtml", LeafType.STRING);
    }

    @Override
    public @Nullable Instant releasedAt() {
        return cursor.scalar("releasedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R semver(
            final Function<GitLabCiCatalogResourceSemverSelector, R> selection) {
        return cursor.object("semver", child -> selection.apply(new GitLabCiCatalogResourceSemverSelectorImpl(child)));
    }
}
