package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabNamespaceProjectStatisticsSelector {

    @Nullable Double buildArtifactsSize();

    @Nullable Double lfsObjectsSize();

    @Nullable Double packagesSize();

    @Nullable Double pipelineArtifactsSize();

    @Nullable Double repositorySize();

    @Nullable Double snippetsSize();

    @Nullable Double storageSize();

    @Nullable Double uploadsSize();

    @Nullable Double wikiSize();
}
