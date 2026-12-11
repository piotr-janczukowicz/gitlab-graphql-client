package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;

    private GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactCentralGoPackageDetailsVersionsFilter from) {
        return new GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactCentralGoPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralGoPackageDetailsVersionsFilter build() {
        return new GitLabArtifactCentralGoPackageDetailsVersionsFilter(sort);
    }
}
