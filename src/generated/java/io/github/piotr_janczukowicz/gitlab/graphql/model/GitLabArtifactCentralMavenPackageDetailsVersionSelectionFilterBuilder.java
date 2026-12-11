package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String search;
    private GitLabArtifactCentralVersionSort sort;

    private GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder() {}

    public static GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder builder() {
        return new GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder();
    }

    public static GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder builder(final GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilter from) {
        return new GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilter build() {
        return new GitLabArtifactCentralMavenPackageDetailsVersionSelectionFilter(createdAfter, createdBefore, search, sort);
    }
}
