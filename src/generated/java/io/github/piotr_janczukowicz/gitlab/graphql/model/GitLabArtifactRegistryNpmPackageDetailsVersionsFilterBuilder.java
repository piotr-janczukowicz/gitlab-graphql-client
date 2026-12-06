package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactRegistryVersionSort sort;

    private GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactRegistryNpmPackageDetailsVersionsFilter from) {
        return new GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactRegistryNpmPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageDetailsVersionsFilter build() {
        return new GitLabArtifactRegistryNpmPackageDetailsVersionsFilter(sort);
    }
}
