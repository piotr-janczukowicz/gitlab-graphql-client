package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRpmPackageVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;
    private String architecture;

    private GitLabArtifactCentralRpmPackageVersionsFilterBuilder() {}

    public static GitLabArtifactCentralRpmPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralRpmPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralRpmPackageVersionsFilterBuilder builder(final GitLabArtifactCentralRpmPackageVersionsFilter from) {
        return new GitLabArtifactCentralRpmPackageVersionsFilterBuilder()
                .sort(from.sort())
                .architecture(from.architecture());
    }

    public GitLabArtifactCentralRpmPackageVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralRpmPackageVersionsFilterBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabArtifactCentralRpmPackageVersionsFilter build() {
        return new GitLabArtifactCentralRpmPackageVersionsFilter(sort, architecture);
    }
}
