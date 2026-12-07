package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryGoPackageVersionsFilterBuilder {

    private GitLabArtifactRegistryVersionSort sort;

    private GitLabArtifactRegistryGoPackageVersionsFilterBuilder() {}

    public static GitLabArtifactRegistryGoPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactRegistryGoPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactRegistryGoPackageVersionsFilterBuilder builder(final GitLabArtifactRegistryGoPackageVersionsFilter from) {
        return new GitLabArtifactRegistryGoPackageVersionsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabArtifactRegistryGoPackageVersionsFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryGoPackageVersionsFilter build() {
        return new GitLabArtifactRegistryGoPackageVersionsFilter(sort);
    }
}
