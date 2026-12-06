package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryMavenPackageVersionsFilterBuilder {

    private GitLabArtifactRegistryVersionSort sort;

    private GitLabArtifactRegistryMavenPackageVersionsFilterBuilder() {}

    public static GitLabArtifactRegistryMavenPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactRegistryMavenPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactRegistryMavenPackageVersionsFilterBuilder builder(final GitLabArtifactRegistryMavenPackageVersionsFilter from) {
        return new GitLabArtifactRegistryMavenPackageVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactRegistryMavenPackageVersionsFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageVersionsFilter build() {
        return new GitLabArtifactRegistryMavenPackageVersionsFilter(sort);
    }
}
