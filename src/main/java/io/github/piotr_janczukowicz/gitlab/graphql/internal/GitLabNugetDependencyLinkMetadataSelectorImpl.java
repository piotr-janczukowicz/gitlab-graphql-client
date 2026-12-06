package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNugetDependencyLinkMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabNugetDependencyLinkMetadataSelectorImpl implements GitLabNugetDependencyLinkMetadataSelector {

    private final Cursor cursor;

    GitLabNugetDependencyLinkMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String targetFramework() {
        return cursor.requiredScalar("targetFramework", LeafType.STRING);
    }
}
