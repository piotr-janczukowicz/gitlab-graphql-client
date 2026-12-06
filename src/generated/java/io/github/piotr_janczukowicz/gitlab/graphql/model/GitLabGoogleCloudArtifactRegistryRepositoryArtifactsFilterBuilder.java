package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder {

    private GitLabGoogleCloudArtifactRegistryArtifactsSort sort;

    private GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder() {}

    public static GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder builder() {
        return new GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder();
    }

    public static GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder builder(final GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilter from) {
        return new GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilterBuilder sort(final GitLabGoogleCloudArtifactRegistryArtifactsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilter build() {
        return new GitLabGoogleCloudArtifactRegistryRepositoryArtifactsFilter(sort);
    }
}
