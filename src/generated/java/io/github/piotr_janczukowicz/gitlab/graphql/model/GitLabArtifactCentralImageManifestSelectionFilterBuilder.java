package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralImageManifestSelectionFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private GitLabArtifactCentralManifestSort sort;
    private Boolean includeReferrers;
    private Boolean includeChildren;

    private GitLabArtifactCentralImageManifestSelectionFilterBuilder() {}

    public static GitLabArtifactCentralImageManifestSelectionFilterBuilder builder() {
        return new GitLabArtifactCentralImageManifestSelectionFilterBuilder();
    }

    public static GitLabArtifactCentralImageManifestSelectionFilterBuilder builder(final GitLabArtifactCentralImageManifestSelectionFilter from) {
        return new GitLabArtifactCentralImageManifestSelectionFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .sort(from.sort())
                .includeReferrers(from.includeReferrers())
                .includeChildren(from.includeChildren());
    }

    public GitLabArtifactCentralImageManifestSelectionFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralImageManifestSelectionFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralImageManifestSelectionFilterBuilder sort(final GitLabArtifactCentralManifestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactCentralImageManifestSelectionFilterBuilder includeReferrers(final Boolean includeReferrers) {
        this.includeReferrers = includeReferrers;
        return this;
    }

    public GitLabArtifactCentralImageManifestSelectionFilterBuilder includeChildren(final Boolean includeChildren) {
        this.includeChildren = includeChildren;
        return this;
    }

    public GitLabArtifactCentralImageManifestSelectionFilter build() {
        return new GitLabArtifactCentralImageManifestSelectionFilter(createdAfter, createdBefore, sort, includeReferrers, includeChildren);
    }
}
