package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRootStorageStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabRootStorageStatisticsSelectorImpl implements GitLabRootStorageStatisticsSelector {

    private final Cursor cursor;

    GitLabRootStorageStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double buildArtifactsSize() {
        return cursor.requiredScalar("buildArtifactsSize", LeafType.FLOAT);
    }

    @Override
    public double containerRegistrySize() {
        return cursor.requiredScalar("containerRegistrySize", LeafType.FLOAT);
    }

    @Override
    public boolean containerRegistrySizeIsEstimated() {
        return cursor.requiredScalar("containerRegistrySizeIsEstimated", LeafType.BOOLEAN);
    }

    @Override
    public double costFactoredStorageSize() {
        return cursor.requiredScalar("costFactoredStorageSize", LeafType.FLOAT);
    }

    @Override
    public double dependencyProxySize() {
        return cursor.requiredScalar("dependencyProxySize", LeafType.FLOAT);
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
    public double pipelineArtifactsSize() {
        return cursor.requiredScalar("pipelineArtifactsSize", LeafType.FLOAT);
    }

    @Deprecated(since = "16.2")
    @Override
    public boolean registrySizeEstimated() {
        return cursor.requiredScalar("registrySizeEstimated", LeafType.BOOLEAN);
    }

    @Override
    public double repositorySize() {
        return cursor.requiredScalar("repositorySize", LeafType.FLOAT);
    }

    @Override
    public double snippetsSize() {
        return cursor.requiredScalar("snippetsSize", LeafType.FLOAT);
    }

    @Override
    public double storageSize() {
        return cursor.requiredScalar("storageSize", LeafType.FLOAT);
    }

    @Override
    public double uploadsSize() {
        return cursor.requiredScalar("uploadsSize", LeafType.FLOAT);
    }

    @Override
    public double wikiSize() {
        return cursor.requiredScalar("wikiSize", LeafType.FLOAT);
    }
}
