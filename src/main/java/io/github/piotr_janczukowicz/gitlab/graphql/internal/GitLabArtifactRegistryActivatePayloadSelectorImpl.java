package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryActivatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryActivatePayloadSelectorImpl implements GitLabArtifactRegistryActivatePayloadSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryActivatePayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabArtifactRegistrySelector, R> selection) {
        return cursor.object("registry", child -> selection.apply(new GitLabArtifactRegistrySelectorImpl(child)));
    }
}
