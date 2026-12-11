package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralDebianPackageVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;

    private GitLabArtifactCentralDebianPackageVersionsFilterBuilder() {}

    public static GitLabArtifactCentralDebianPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralDebianPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralDebianPackageVersionsFilterBuilder builder(final GitLabArtifactCentralDebianPackageVersionsFilter from) {
        return new GitLabArtifactCentralDebianPackageVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactCentralDebianPackageVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralDebianPackageVersionsFilter build() {
        return new GitLabArtifactCentralDebianPackageVersionsFilter(sort);
    }
}
