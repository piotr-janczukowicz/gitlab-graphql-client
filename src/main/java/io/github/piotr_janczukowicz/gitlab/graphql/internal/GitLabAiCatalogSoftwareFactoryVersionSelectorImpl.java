package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogSoftwareFactoryVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogSoftwareFactoryVersionSelectorImpl implements GitLabAiCatalogSoftwareFactoryVersionSelector {

    private final Cursor cursor;

    GitLabAiCatalogSoftwareFactoryVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R configuration(
            final Function<GitLabAiCatalogSoftwareFactoryConfigurationSelector, R> selection) {
        return cursor.object(
                "configuration",
                child -> selection.apply(new GitLabAiCatalogSoftwareFactoryConfigurationSelectorImpl(child)));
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
    public @Nullable String definition() {
        return cursor.scalar("definition", LeafType.STRING);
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
}
