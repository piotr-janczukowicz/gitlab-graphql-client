package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;
    private Instant createdAfter;
    private Instant createdBefore;
    private String search;

    private GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder() {}

    public static GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder builder(final GitLabArtifactCentralMavenPackageDetailsVersionsFilter from) {
        return new GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder()
                .sort(from.sort())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search());
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsVersionsFilter build() {
        return new GitLabArtifactCentralMavenPackageDetailsVersionsFilter(sort, createdAfter, createdBefore, search);
    }
}
