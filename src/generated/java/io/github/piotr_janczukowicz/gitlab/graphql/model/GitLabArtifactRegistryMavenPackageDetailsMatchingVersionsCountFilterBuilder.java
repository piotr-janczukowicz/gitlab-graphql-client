package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String search;

    private GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder() {}

    public static GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder builder() {
        return new GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder();
    }

    public static GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder builder(final GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilter from) {
        return new GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .search(from.search());
    }

    public GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilter build() {
        return new GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilter(createdAfter, createdBefore, search);
    }
}
