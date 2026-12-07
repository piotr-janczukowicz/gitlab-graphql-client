package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRpmPackageVersionsFilterBuilder {

    private GitLabArtifactRegistryVersionSort sort;
    private String architecture;

    private GitLabArtifactRegistryRpmPackageVersionsFilterBuilder() {}

    public static GitLabArtifactRegistryRpmPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactRegistryRpmPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactRegistryRpmPackageVersionsFilterBuilder builder(final GitLabArtifactRegistryRpmPackageVersionsFilter from) {
        return new GitLabArtifactRegistryRpmPackageVersionsFilterBuilder()
                .sort(from.sort())
                .architecture(from.architecture());
    }

    public GitLabArtifactRegistryRpmPackageVersionsFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryRpmPackageVersionsFilterBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabArtifactRegistryRpmPackageVersionsFilter build() {
        return new GitLabArtifactRegistryRpmPackageVersionsFilter(sort, architecture);
    }
}
