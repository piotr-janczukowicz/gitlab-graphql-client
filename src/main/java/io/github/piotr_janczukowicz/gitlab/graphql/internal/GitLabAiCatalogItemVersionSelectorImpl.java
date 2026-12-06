package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogItemVersionSelectorImpl implements GitLabAiCatalogItemVersionSelector {

    private final Cursor cursor;

    GitLabAiCatalogItemVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public boolean deprecated() {
        return cursor.requiredScalar("deprecated", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String humanVersionName() {
        return cursor.scalar("humanVersionName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R item(final Function<GitLabAiCatalogItemSelector, R> selection) {
        return cursor.requiredObject("item", child -> selection.apply(new GitLabAiCatalogItemSelectorImpl(child)));
    }

    @Override
    public boolean released() {
        return cursor.requiredScalar("released", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant releasedAt() {
        return cursor.scalar("releasedAt", LeafType.INSTANT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String versionName() {
        return cursor.scalar("versionName", LeafType.STRING);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabAiCatalogItemVersionSelector.class, type, selection);
    }
}
