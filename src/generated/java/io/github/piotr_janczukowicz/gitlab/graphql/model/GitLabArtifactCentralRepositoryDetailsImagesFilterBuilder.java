package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder {

    private String search;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant lastDownloadedBefore;

    private GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder() {}

    public static GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder builder() {
        return new GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder();
    }

    public static GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder builder(final GitLabArtifactCentralRepositoryDetailsImagesFilter from) {
        return new GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder()
                .search(from.search())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .lastDownloadedBefore(from.lastDownloadedBefore());
    }

    public GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder lastDownloadedBefore(final Instant lastDownloadedBefore) {
        this.lastDownloadedBefore = lastDownloadedBefore;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsImagesFilter build() {
        return new GitLabArtifactCentralRepositoryDetailsImagesFilter(search, createdAfter, createdBefore, lastDownloadedBefore);
    }
}
