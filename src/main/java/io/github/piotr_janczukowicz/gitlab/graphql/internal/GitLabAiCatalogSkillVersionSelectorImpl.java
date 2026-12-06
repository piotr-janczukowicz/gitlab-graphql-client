package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSkillVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogSkillVersionSelectorImpl implements GitLabAiCatalogSkillVersionSelector {

    private final Cursor cursor;

    GitLabAiCatalogSkillVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String authorName() {
        return cursor.scalar("authorName", LeafType.STRING);
    }

    @Override
    public @Nullable String blobSha() {
        return cursor.scalar("blobSha", LeafType.STRING);
    }

    @Override
    public @Nullable String commitSha() {
        return cursor.scalar("commitSha", LeafType.STRING);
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
    public @Nullable String gitRef() {
        return cursor.scalar("gitRef", LeafType.STRING);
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
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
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
}
