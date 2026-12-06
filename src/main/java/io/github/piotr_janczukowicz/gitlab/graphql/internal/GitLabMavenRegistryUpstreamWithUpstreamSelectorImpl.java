package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistryUpstreamWithUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenTargetUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMavenRegistryUpstreamWithUpstreamSelectorImpl
        implements GitLabMavenRegistryUpstreamWithUpstreamSelector {

    private final Cursor cursor;

    GitLabMavenRegistryUpstreamWithUpstreamSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int position() {
        return cursor.requiredScalar("position", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R targetUpstream(
            final Function<GitLabMavenTargetUpstreamSelector, R> selection) {
        return cursor.object(
                "targetUpstream", child -> selection.apply(new GitLabMavenTargetUpstreamSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R upstream(final Function<GitLabMavenUpstreamSelector, R> selection) {
        return cursor.requiredObject("upstream", child -> selection.apply(new GitLabMavenUpstreamSelectorImpl(child)));
    }
}
