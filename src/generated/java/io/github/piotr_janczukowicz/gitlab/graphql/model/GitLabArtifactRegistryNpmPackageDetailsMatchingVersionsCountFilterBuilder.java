package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String search;

    private GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder() {}

    public static GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder builder() {
        return new GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder();
    }

    public static GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder builder(final GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilter from) {
        return new GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search());
    }

    public GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilter build() {
        return new GitLabArtifactRegistryNpmPackageDetailsMatchingVersionsCountFilter(createdAfter, createdBefore, search);
    }
}
