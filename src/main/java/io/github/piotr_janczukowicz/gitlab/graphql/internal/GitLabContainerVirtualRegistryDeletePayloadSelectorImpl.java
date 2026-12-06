package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerVirtualRegistryDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerVirtualRegistryDeletePayloadSelectorImpl
        implements GitLabContainerVirtualRegistryDeletePayloadSelector {

    private final Cursor cursor;

    GitLabContainerVirtualRegistryDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R registry(
            final Function<GitLabContainerRegistrySelector, R> selection) {
        return cursor.object("registry", child -> selection.apply(new GitLabContainerRegistrySelectorImpl(child)));
    }
}
