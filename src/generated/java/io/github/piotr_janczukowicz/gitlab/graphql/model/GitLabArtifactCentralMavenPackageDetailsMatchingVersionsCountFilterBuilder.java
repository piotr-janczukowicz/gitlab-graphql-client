package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String search;

    private GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder() {}

    public static GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder builder() {
        return new GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder();
    }

    public static GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder builder(final GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilter from) {
        return new GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search());
    }

    public GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilter build() {
        return new GitLabArtifactCentralMavenPackageDetailsMatchingVersionsCountFilter(createdAfter, createdBefore, search);
    }
}
