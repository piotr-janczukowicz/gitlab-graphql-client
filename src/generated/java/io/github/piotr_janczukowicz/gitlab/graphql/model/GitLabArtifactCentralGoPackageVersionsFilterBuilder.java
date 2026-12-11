package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralGoPackageVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;

    private GitLabArtifactCentralGoPackageVersionsFilterBuilder() {}

    public static GitLabArtifactCentralGoPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralGoPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralGoPackageVersionsFilterBuilder builder(final GitLabArtifactCentralGoPackageVersionsFilter from) {
        return new GitLabArtifactCentralGoPackageVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactCentralGoPackageVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralGoPackageVersionsFilter build() {
        return new GitLabArtifactCentralGoPackageVersionsFilter(sort);
    }
}
