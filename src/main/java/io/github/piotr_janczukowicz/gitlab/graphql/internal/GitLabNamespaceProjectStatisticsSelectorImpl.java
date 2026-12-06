package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceProjectStatisticsSelectorImpl implements GitLabNamespaceProjectStatisticsSelector {

    private final Cursor cursor;

    GitLabNamespaceProjectStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double buildArtifactsSize() {
        return cursor.scalar("buildArtifactsSize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double lfsObjectsSize() {
        return cursor.scalar("lfsObjectsSize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double packagesSize() {
        return cursor.scalar("packagesSize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double pipelineArtifactsSize() {
        return cursor.scalar("pipelineArtifactsSize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double repositorySize() {
        return cursor.scalar("repositorySize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double snippetsSize() {
        return cursor.scalar("snippetsSize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double storageSize() {
        return cursor.scalar("storageSize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double uploadsSize() {
        return cursor.scalar("uploadsSize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double wikiSize() {
        return cursor.scalar("wikiSize", LeafType.FLOAT);
    }
}
