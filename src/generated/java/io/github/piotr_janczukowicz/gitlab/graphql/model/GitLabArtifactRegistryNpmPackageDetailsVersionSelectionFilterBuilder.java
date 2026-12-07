package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String search;
    private GitLabArtifactRegistryVersionSort sort;

    private GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder() {}

    public static GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder builder() {
        return new GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder();
    }

    public static GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder builder(final GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilter from) {
        return new GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilter build() {
        return new GitLabArtifactRegistryNpmPackageDetailsVersionSelectionFilter(createdAfter, createdBefore, search, sort);
    }
}
