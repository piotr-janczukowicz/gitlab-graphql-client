package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;
    private Instant createdAfter;
    private Instant createdBefore;
    private String search;

    private GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactCentralNpmPackageDetailsVersionsFilter from) {
        return new GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder()
                .sort(from.sort())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search());
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionsFilter build() {
        return new GitLabArtifactCentralNpmPackageDetailsVersionsFilter(sort, createdAfter, createdBefore, search);
    }
}
