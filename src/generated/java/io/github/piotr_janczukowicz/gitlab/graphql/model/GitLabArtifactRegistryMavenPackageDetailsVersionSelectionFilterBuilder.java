package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String search;
    private GitLabArtifactRegistryVersionSort sort;

    private GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder() {}

    public static GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder builder() {
        return new GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder();
    }

    public static GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder builder(final GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilter from) {
        return new GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilterBuilder sort(final GitLabArtifactRegistryVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilter build() {
        return new GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilter(createdAfter, createdBefore, search, sort);
    }
}
