package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabGoogleCloudArtifactRegistryRepositorySelector {

    String artifactRegistryRepositoryUrl();

    <R extends @Nullable Object> Connection<R> artifacts(
            Paging paging,
            GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilter filter,
            Function<GitLabGoogleCloudArtifactRegistryArtifactSelector, R> selection);

    <R extends @Nullable Object> Connection<R> artifacts(
            Paging paging, Function<GitLabGoogleCloudArtifactRegistryArtifactSelector, R> selection);

    String projectId();

    String repository();
}
