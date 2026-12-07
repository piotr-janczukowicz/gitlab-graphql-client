package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactRegistryVersionSort sort;
    private String architecture;

    private GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactRegistryRpmPackageDetailsVersionsFilter from) {
        return new GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder()
                .sort(from.sort())
                .architecture(from.architecture());
    }

    public GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryRpmPackageDetailsVersionsFilterBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabArtifactRegistryRpmPackageDetailsVersionsFilter build() {
        return new GitLabArtifactRegistryRpmPackageDetailsVersionsFilter(sort, architecture);
    }
}
