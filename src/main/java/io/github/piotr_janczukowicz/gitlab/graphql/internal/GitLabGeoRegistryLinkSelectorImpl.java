package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryLinkType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabGeoRegistryLinkSelectorImpl implements GitLabGeoRegistryLinkSelector {

    private final Cursor cursor;

    GitLabGeoRegistryLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public String text() {
        return cursor.requiredScalar("text", LeafType.STRING);
    }

    @Override
    public GitLabGeoRegistryLinkType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabGeoRegistryLinkType::of, GitLabGeoRegistryLinkType.VIEW_MODEL));
    }
}
