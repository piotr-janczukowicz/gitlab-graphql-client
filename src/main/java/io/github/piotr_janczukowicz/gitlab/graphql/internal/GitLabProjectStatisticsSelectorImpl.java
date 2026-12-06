package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabProjectStatisticsSelectorImpl implements GitLabProjectStatisticsSelector {

    private final Cursor cursor;

    GitLabProjectStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double buildArtifactsSize() {
        return cursor.requiredScalar("buildArtifactsSize", LeafType.FLOAT);
    }

    @Override
    public double commitCount() {
        return cursor.requiredScalar("commitCount", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double containerRegistrySize() {
        return cursor.scalar("containerRegistrySize", LeafType.FLOAT);
    }

    @Override
    public double costFactoredBuildArtifactsSize() {
        return cursor.requiredScalar("costFactoredBuildArtifactsSize", LeafType.FLOAT);
    }

    @Override
    public double costFactoredLfsObjectsSize() {
        return cursor.requiredScalar("costFactoredLfsObjectsSize", LeafType.FLOAT);
    }

    @Override
    public double costFactoredPackagesSize() {
        return cursor.requiredScalar("costFactoredPackagesSize", LeafType.FLOAT);
    }

    @Override
    public double costFactoredRepositorySize() {
        return cursor.requiredScalar("costFactoredRepositorySize", LeafType.FLOAT);
    }

    @Override
    public double costFactoredSnippetsSize() {
        return cursor.requiredScalar("costFactoredSnippetsSize", LeafType.FLOAT);
    }

    @Override
    public double costFactoredStorageSize() {
        return cursor.requiredScalar("costFactoredStorageSize", LeafType.FLOAT);
    }

    @Override
    public double costFactoredWikiSize() {
        return cursor.requiredScalar("costFactoredWikiSize", LeafType.FLOAT);
    }

    @Override
    public double lfsObjectsSize() {
        return cursor.requiredScalar("lfsObjectsSize", LeafType.FLOAT);
    }

    @Override
    public double packagesSize() {
        return cursor.requiredScalar("packagesSize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double pipelineArtifactsSize() {
        return cursor.scalar("pipelineArtifactsSize", LeafType.FLOAT);
    }

    @Override
    public double repositorySize() {
        return cursor.requiredScalar("repositorySize", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double snippetsSize() {
        return cursor.scalar("snippetsSize", LeafType.FLOAT);
    }

    @Override
    public double storageSize() {
        return cursor.requiredScalar("storageSize", LeafType.FLOAT);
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
