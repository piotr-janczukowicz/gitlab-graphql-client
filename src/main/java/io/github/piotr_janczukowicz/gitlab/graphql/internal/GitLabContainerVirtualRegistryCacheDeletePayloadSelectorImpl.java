package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerVirtualRegistryCacheDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerVirtualRegistryCacheDeletePayloadSelectorImpl
        implements GitLabContainerVirtualRegistryCacheDeletePayloadSelector {

    private final Cursor cursor;

    GitLabContainerVirtualRegistryCacheDeletePayloadSelectorImpl(final Cursor cursor) {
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
