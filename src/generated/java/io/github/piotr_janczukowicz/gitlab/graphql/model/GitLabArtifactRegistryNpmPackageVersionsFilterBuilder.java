package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryNpmPackageVersionsFilterBuilder {

    private GitLabArtifactRegistryVersionSort sort;

    private GitLabArtifactRegistryNpmPackageVersionsFilterBuilder() {}

    public static GitLabArtifactRegistryNpmPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactRegistryNpmPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactRegistryNpmPackageVersionsFilterBuilder builder(final GitLabArtifactRegistryNpmPackageVersionsFilter from) {
        return new GitLabArtifactRegistryNpmPackageVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactRegistryNpmPackageVersionsFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageVersionsFilter build() {
        return new GitLabArtifactRegistryNpmPackageVersionsFilter(sort);
    }
}
