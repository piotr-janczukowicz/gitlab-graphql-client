package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder {

    private String search;

    private GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder() {}

    public static GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder builder() {
        return new GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder();
    }

    public static GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder builder(final GitLabArtifactRegistryRepositoryDetailsPackagesFilter from) {
        return new GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder()
                .search(from.search());
    }

    public GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactRegistryRepositoryDetailsPackagesFilter build() {
        return new GitLabArtifactRegistryRepositoryDetailsPackagesFilter(search);
    }
}
