package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;

    private GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactCentralDebianPackageDetailsVersionsFilter from) {
        return new GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactCentralDebianPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralDebianPackageDetailsVersionsFilter build() {
        return new GitLabArtifactCentralDebianPackageDetailsVersionsFilter(sort);
    }
}
