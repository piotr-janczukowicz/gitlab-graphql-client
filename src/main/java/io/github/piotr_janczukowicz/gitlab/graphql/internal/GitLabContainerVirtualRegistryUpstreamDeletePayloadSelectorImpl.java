package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryUpstreamWithRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerVirtualRegistryUpstreamDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerVirtualRegistryUpstreamDeletePayloadSelectorImpl
        implements GitLabContainerVirtualRegistryUpstreamDeletePayloadSelector {

    private final Cursor cursor;

    GitLabContainerVirtualRegistryUpstreamDeletePayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabContainerRegistryUpstreamWithRegistrySelector, R> selection) {
        return cursor.object(
                "registryUpstream",
                child -> selection.apply(new GitLabContainerRegistryUpstreamWithRegistrySelectorImpl(child)));
    }
}
