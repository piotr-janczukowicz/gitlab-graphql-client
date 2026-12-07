package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactRegistryImageManifestSelectionFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private GitLabArtifactRegistryManifestSort sort;
    private Boolean includeReferrers;

    private GitLabArtifactRegistryImageManifestSelectionFilterBuilder() {}

    public static GitLabArtifactRegistryImageManifestSelectionFilterBuilder builder() {
        return new GitLabArtifactRegistryImageManifestSelectionFilterBuilder();
    }

    public static GitLabArtifactRegistryImageManifestSelectionFilterBuilder builder(final GitLabArtifactRegistryImageManifestSelectionFilter from) {
        return new GitLabArtifactRegistryImageManifestSelectionFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .sort(from.sort())
                .includeReferrers(from.includeReferrers());
    }

    public GitLabArtifactRegistryImageManifestSelectionFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactRegistryImageManifestSelectionFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactRegistryImageManifestSelectionFilterBuilder sort(final GitLabArtifactRegistryManifestSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabArtifactRegistryImageManifestSelectionFilterBuilder includeReferrers(final Boolean includeReferrers) {
        this.includeReferrers = includeReferrers;
        return this;
    }

    public GitLabArtifactRegistryImageManifestSelectionFilter build() {
        return new GitLabArtifactRegistryImageManifestSelectionFilter(createdAfter, createdBefore, sort, includeReferrers);
    }
}
