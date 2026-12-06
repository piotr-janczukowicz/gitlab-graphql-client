package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactRegistryVersionSort sort;

    private GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactRegistryMavenPackageDetailsVersionsFilter from) {
        return new GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactRegistryMavenPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageDetailsVersionsFilter build() {
        return new GitLabArtifactRegistryMavenPackageDetailsVersionsFilter(sort);
    }
}
