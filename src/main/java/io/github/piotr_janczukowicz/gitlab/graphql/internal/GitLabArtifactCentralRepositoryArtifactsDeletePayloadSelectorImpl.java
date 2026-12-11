package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryArtifactsDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRepositoryArtifactsDeletePayloadSelectorImpl
        implements GitLabArtifactCentralRepositoryArtifactsDeletePayloadSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRepositoryArtifactsDeletePayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabArtifactCentralRepositorySelector, R> selection) {
        return cursor.object(
                "repository", child -> selection.apply(new GitLabArtifactCentralRepositorySelectorImpl(child)));
    }
}
