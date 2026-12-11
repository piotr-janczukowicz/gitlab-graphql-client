package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String search;

    private GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder() {}

    public static GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder builder() {
        return new GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder();
    }

    public static GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder builder(final GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilter from) {
        return new GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search());
    }

    public GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilter build() {
        return new GitLabArtifactCentralNpmPackageDetailsMatchingVersionsCountFilter(createdAfter, createdBefore, search);
    }
}
