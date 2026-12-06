package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryNpmDistTagSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactRegistryNpmDistTagSelectorImpl implements GitLabArtifactRegistryNpmDistTagSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryNpmDistTagSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public String version() {
        return cursor.requiredScalar("version", LeafType.STRING);
    }

    @Override
    public String versionId() {
        return cursor.requiredScalar("versionId", LeafType.STRING);
    }
}
