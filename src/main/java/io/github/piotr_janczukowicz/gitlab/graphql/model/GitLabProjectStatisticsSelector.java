package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectStatisticsSelector {

    double buildArtifactsSize();

    double commitCount();

    @Nullable Double containerRegistrySize();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double costFactoredBuildArtifactsSize();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double costFactoredLfsObjectsSize();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double costFactoredPackagesSize();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double costFactoredRepositorySize();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double costFactoredSnippetsSize();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double costFactoredStorageSize();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    double costFactoredWikiSize();

    double lfsObjectsSize();

    double packagesSize();

    @Nullable Double pipelineArtifactsSize();

    double repositorySize();

    @Nullable Double snippetsSize();

    double storageSize();

    @Nullable Double uploadsSize();

    @Nullable Double wikiSize();
}
