package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenVirtualRegistryDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMavenVirtualRegistryDeletePayloadSelectorImpl
        implements GitLabMavenVirtualRegistryDeletePayloadSelector {

    private final Cursor cursor;

    GitLabMavenVirtualRegistryDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R registry(final Function<GitLabMavenRegistrySelector, R> selection) {
        return cursor.object("registry", child -> selection.apply(new GitLabMavenRegistrySelectorImpl(child)));
    }
}
