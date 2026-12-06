package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryContainerTagDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryContainerTagDeletePayloadSelectorImpl
        implements GitLabArtifactRegistryContainerTagDeletePayloadSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryContainerTagDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R repository(
            final Function<GitLabArtifactRegistryRepositorySelector, R> selection) {
        return cursor.object(
                "repository", child -> selection.apply(new GitLabArtifactRegistryRepositorySelectorImpl(child)));
    }
}
