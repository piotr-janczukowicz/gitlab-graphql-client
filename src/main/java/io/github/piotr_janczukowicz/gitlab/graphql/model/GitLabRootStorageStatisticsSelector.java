package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

public interface GitLabRootStorageStatisticsSelector {

    double buildArtifactsSize();

    double containerRegistrySize();

    boolean containerRegistrySizeIsEstimated();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double costFactoredStorageSize();

    double dependencyProxySize();

    double lfsObjectsSize();

    double packagesSize();

    double pipelineArtifactsSize();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.2")
    boolean registrySizeEstimated();

    double repositorySize();

    double snippetsSize();

    double storageSize();

    double uploadsSize();

    double wikiSize();
}
