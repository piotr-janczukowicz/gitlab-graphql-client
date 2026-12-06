package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNugetMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabNugetMetadataSelectorImpl implements GitLabNugetMetadataSelector {

    private final Cursor cursor;

    GitLabNugetMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String iconUrl() {
        return cursor.scalar("iconUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String licenseUrl() {
        return cursor.scalar("licenseUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String projectUrl() {
        return cursor.scalar("projectUrl", LeafType.STRING);
    }
}
