package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamTargetGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMavenLocalUpstreamTargetGroupSelectorImpl implements GitLabMavenLocalUpstreamTargetGroupSelector {

    private final Cursor cursor;

    GitLabMavenLocalUpstreamTargetGroupSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String fullPath() {
        return cursor.requiredScalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
