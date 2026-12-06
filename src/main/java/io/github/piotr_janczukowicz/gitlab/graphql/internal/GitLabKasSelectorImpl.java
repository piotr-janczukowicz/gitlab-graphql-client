package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKasSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabKasSelectorImpl implements GitLabKasSelector {

    private final Cursor cursor;

    GitLabKasSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String externalK8sProxyUrl() {
        return cursor.scalar("externalK8sProxyUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String externalUrl() {
        return cursor.scalar("externalUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }
}
