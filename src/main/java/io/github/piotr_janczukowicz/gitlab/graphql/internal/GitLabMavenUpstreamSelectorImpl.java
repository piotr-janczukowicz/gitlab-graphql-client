package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMavenUpstreamSelectorImpl implements GitLabMavenUpstreamSelector {

    private final Cursor cursor;

    GitLabMavenUpstreamSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public int metadataCacheValidityHours() {
        return cursor.requiredScalar("metadataCacheValidityHours", LeafType.INT);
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
    public int rulesCount() {
        return cursor.requiredScalar("rulesCount", LeafType.INT);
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
