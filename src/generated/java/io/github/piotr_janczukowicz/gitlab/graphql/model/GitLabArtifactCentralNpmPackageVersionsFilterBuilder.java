package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralNpmPackageVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;
    private Instant createdAfter;
    private Instant createdBefore;
    private String search;

    private GitLabArtifactCentralNpmPackageVersionsFilterBuilder() {}

    public static GitLabArtifactCentralNpmPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralNpmPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralNpmPackageVersionsFilterBuilder builder(final GitLabArtifactCentralNpmPackageVersionsFilter from) {
        return new GitLabArtifactCentralNpmPackageVersionsFilterBuilder()
                .sort(from.sort())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search());
    }

    public GitLabArtifactCentralNpmPackageVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralNpmPackageVersionsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralNpmPackageVersionsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralNpmPackageVersionsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralNpmPackageVersionsFilter build() {
        return new GitLabArtifactCentralNpmPackageVersionsFilter(sort, createdAfter, createdBefore, search);
    }
}
