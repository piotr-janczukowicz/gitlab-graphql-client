package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectStatisticsRedirectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabProjectStatisticsRedirectSelectorImpl implements GitLabProjectStatisticsRedirectSelector {

    private final Cursor cursor;

    GitLabProjectStatisticsRedirectSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String buildArtifacts() {
        return cursor.requiredScalar("buildArtifacts", LeafType.STRING);
    }

    @Override
    public String containerRegistry() {
        return cursor.requiredScalar("containerRegistry", LeafType.STRING);
    }

    @Override
    public String packages() {
        return cursor.requiredScalar("packages", LeafType.STRING);
    }

    @Override
    public String repository() {
        return cursor.requiredScalar("repository", LeafType.STRING);
    }

    @Override
    public String snippets() {
        return cursor.requiredScalar("snippets", LeafType.STRING);
    }

    @Override
    public String wiki() {
        return cursor.requiredScalar("wiki", LeafType.STRING);
    }
}
