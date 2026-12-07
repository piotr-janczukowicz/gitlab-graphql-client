package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactRegistryVersionSort sort;

    private GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactRegistryGoPackageDetailsVersionsFilter from) {
        return new GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactRegistryGoPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryGoPackageDetailsVersionsFilter build() {
        return new GitLabArtifactRegistryGoPackageDetailsVersionsFilter(sort);
    }
}
