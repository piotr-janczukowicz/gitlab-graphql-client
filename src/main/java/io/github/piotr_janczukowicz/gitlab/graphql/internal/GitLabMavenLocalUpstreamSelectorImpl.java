package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamTargetGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamTargetProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMavenLocalUpstreamSelectorImpl implements GitLabMavenLocalUpstreamSelector {

    private final Cursor cursor;

    GitLabMavenLocalUpstreamSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int cacheValidityHours() {
        return cursor.requiredScalar("cacheValidityHours", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R localGroup(
            final Function<GitLabMavenLocalUpstreamTargetGroupSelector, R> selection) {
        return cursor.object(
                "localGroup", child -> selection.apply(new GitLabMavenLocalUpstreamTargetGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R localProject(
            final Function<GitLabMavenLocalUpstreamTargetProjectSelector, R> selection) {
        return cursor.object(
                "localProject", child -> selection.apply(new GitLabMavenLocalUpstreamTargetProjectSelectorImpl(child)));
    }

    @Override
    public int metadataCacheValidityHours() {
        return cursor.requiredScalar("metadataCacheValidityHours", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
