package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositoryAssociationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositorySummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryUpstreamRepositoryAssociationSelectorImpl
        implements GitLabArtifactRegistryUpstreamRepositoryAssociationSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryUpstreamRepositoryAssociationSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R upstreamRepository(
            final Function<GitLabArtifactRegistryUpstreamRepositorySummarySelector, R> selection) {
        return cursor.requiredObject(
                "upstreamRepository",
                child -> selection.apply(new GitLabArtifactRegistryUpstreamRepositorySummarySelectorImpl(child)));
    }
}
