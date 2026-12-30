package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private Boolean includeReferrers;
    private Boolean includeChildren;

    private GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder() {}

    public static GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder builder() {
        return new GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder();
    }

    public static GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder builder(final GitLabArtifactCentralImageMatchingManifestsCountFilter from) {
        return new GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .includeReferrers(from.includeReferrers())
                .includeChildren(from.includeChildren());
    }

    public GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder includeReferrers(final Boolean includeReferrers) {
        this.includeReferrers = includeReferrers;
        return this;
    }

    public GitLabArtifactCentralImageMatchingManifestsCountFilterBuilder includeChildren(final Boolean includeChildren) {
        this.includeChildren = includeChildren;
        return this;
    }

    public GitLabArtifactCentralImageMatchingManifestsCountFilter build() {
        return new GitLabArtifactCentralImageMatchingManifestsCountFilter(createdAfter, createdBefore, includeReferrers, includeChildren);
    }
}
