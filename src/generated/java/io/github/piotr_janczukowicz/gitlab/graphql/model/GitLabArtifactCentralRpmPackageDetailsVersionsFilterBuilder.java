package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;
    private String architecture;

    private GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactCentralRpmPackageDetailsVersionsFilter from) {
        return new GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder()
                .sort(from.sort())
                .architecture(from.architecture());
    }

    public GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralRpmPackageDetailsVersionsFilterBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabArtifactCentralRpmPackageDetailsVersionsFilter build() {
        return new GitLabArtifactCentralRpmPackageDetailsVersionsFilter(sort, architecture);
    }
}
