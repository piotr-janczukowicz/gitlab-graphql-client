package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder {

    private String search;

    private GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder() {}

    public static GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder builder() {
        return new GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder();
    }

    public static GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder builder(final GitLabArtifactCentralRepositoryDetailsPackagesFilter from) {
        return new GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder()
                .search(from.search());
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilter build() {
        return new GitLabArtifactCentralRepositoryDetailsPackagesFilter(search);
    }
}
