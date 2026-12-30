package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralImageManifestsFilterBuilder {

    private GitLabArtifactCentralManifestSort sort;
    private Boolean includeReferrers;
    private Boolean includeChildren;
    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabArtifactCentralImageManifestsFilterBuilder() {}

    public static GitLabArtifactCentralImageManifestsFilterBuilder builder() {
        return new GitLabArtifactCentralImageManifestsFilterBuilder();
    }

    public static GitLabArtifactCentralImageManifestsFilterBuilder builder(final GitLabArtifactCentralImageManifestsFilter from) {
        return new GitLabArtifactCentralImageManifestsFilterBuilder()
                .sort(from.sort())
                .includeReferrers(from.includeReferrers())
                .includeChildren(from.includeChildren())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabArtifactCentralImageManifestsFilterBuilder sort(final GitLabArtifactCentralManifestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralImageManifestsFilterBuilder includeReferrers(final Boolean includeReferrers) {
        this.includeReferrers = includeReferrers;
        return this;
    }

    public GitLabArtifactCentralImageManifestsFilterBuilder includeChildren(final Boolean includeChildren) {
        this.includeChildren = includeChildren;
        return this;
    }

    public GitLabArtifactCentralImageManifestsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralImageManifestsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralImageManifestsFilter build() {
        return new GitLabArtifactCentralImageManifestsFilter(sort, includeReferrers, includeChildren, createdAfter, createdBefore);
    }
}
