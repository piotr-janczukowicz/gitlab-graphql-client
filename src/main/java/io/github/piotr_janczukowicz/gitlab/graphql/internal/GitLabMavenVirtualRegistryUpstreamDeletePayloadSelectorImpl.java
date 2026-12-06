package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistryUpstreamWithRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenVirtualRegistryUpstreamDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMavenVirtualRegistryUpstreamDeletePayloadSelectorImpl
        implements GitLabMavenVirtualRegistryUpstreamDeletePayloadSelector {

    private final Cursor cursor;

    GitLabMavenVirtualRegistryUpstreamDeletePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R registryUpstream(
            final Function<GitLabMavenRegistryUpstreamWithRegistrySelector, R> selection) {
        return cursor.object(
                "registryUpstream",
                child -> selection.apply(new GitLabMavenRegistryUpstreamWithRegistrySelectorImpl(child)));
    }
}
