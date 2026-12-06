package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistryUpstreamWithRegistrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMavenRegistryUpstreamWithRegistrySelectorImpl
        implements GitLabMavenRegistryUpstreamWithRegistrySelector {

    private final Cursor cursor;

    GitLabMavenRegistryUpstreamWithRegistrySelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R registry(final Function<GitLabMavenRegistrySelector, R> selection) {
        return cursor.requiredObject("registry", child -> selection.apply(new GitLabMavenRegistrySelectorImpl(child)));
    }
}
