package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private Boolean includeReferrers;

    private GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder() {}

    public static GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder builder() {
        return new GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder();
    }

    public static GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder builder(final GitLabArtifactRegistryImageMatchingManifestsCountFilter from) {
        return new GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .includeReferrers(from.includeReferrers());
    }

    public GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactRegistryImageMatchingManifestsCountFilterBuilder includeReferrers(final Boolean includeReferrers) {
        this.includeReferrers = includeReferrers;
        return this;
    }

    public GitLabArtifactRegistryImageMatchingManifestsCountFilter build() {
        return new GitLabArtifactRegistryImageMatchingManifestsCountFilter(createdAfter, createdBefore, includeReferrers);
    }
}
