package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String search;
    private GitLabArtifactCentralVersionSort sort;

    private GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder() {}

    public static GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder builder() {
        return new GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder();
    }

    public static GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder builder(final GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilter from) {
        return new GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilter build() {
        return new GitLabArtifactCentralNpmPackageDetailsVersionSelectionFilter(createdAfter, createdBefore, search, sort);
    }
}
