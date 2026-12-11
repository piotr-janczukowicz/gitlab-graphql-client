package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralMavenPackageVersionsFilterBuilder {

    private GitLabArtifactCentralVersionSort sort;
    private Instant createdAfter;
    private Instant createdBefore;
    private String search;

    private GitLabArtifactCentralMavenPackageVersionsFilterBuilder() {}

    public static GitLabArtifactCentralMavenPackageVersionsFilterBuilder builder() {
        return new GitLabArtifactCentralMavenPackageVersionsFilterBuilder();
    }

    public static GitLabArtifactCentralMavenPackageVersionsFilterBuilder builder(final GitLabArtifactCentralMavenPackageVersionsFilter from) {
        return new GitLabArtifactCentralMavenPackageVersionsFilterBuilder()
                .sort(from.sort())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search());
    }

    public GitLabArtifactCentralMavenPackageVersionsFilterBuilder sort(final GitLabArtifactCentralVersionSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralMavenPackageVersionsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralMavenPackageVersionsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralMavenPackageVersionsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralMavenPackageVersionsFilter build() {
        return new GitLabArtifactCentralMavenPackageVersionsFilter(sort, createdAfter, createdBefore, search);
    }
}
