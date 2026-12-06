package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryImageManifestsFilterBuilder {

    private GitLabArtifactRegistryManifestSort sort;
    private Boolean includeReferrers;

    private GitLabArtifactRegistryImageManifestsFilterBuilder() {}

    public static GitLabArtifactRegistryImageManifestsFilterBuilder builder() {
        return new GitLabArtifactRegistryImageManifestsFilterBuilder();
    }

    public static GitLabArtifactRegistryImageManifestsFilterBuilder builder(final GitLabArtifactRegistryImageManifestsFilter from) {
        return new GitLabArtifactRegistryImageManifestsFilterBuilder()
                .sort(from.sort())
                .includeReferrers(from.includeReferrers());
    }

    public GitLabArtifactRegistryImageManifestsFilterBuilder sort(final GitLabArtifactRegistryManifestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryImageManifestsFilterBuilder includeReferrers(final Boolean includeReferrers) {
        this.includeReferrers = includeReferrers;
        return this;
    }

    public GitLabArtifactRegistryImageManifestsFilter build() {
        return new GitLabArtifactRegistryImageManifestsFilter(sort, includeReferrers);
    }
}
