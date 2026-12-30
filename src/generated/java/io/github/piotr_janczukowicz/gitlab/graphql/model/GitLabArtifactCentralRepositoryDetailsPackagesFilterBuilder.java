package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.math.BigInteger;
import java.time.Instant;

@Generated
public final class GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder {

    private String search;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant lastDownloadedBefore;
    private BigInteger sizeMin;
    private BigInteger sizeMax;

    private GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder() {}

    public static GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder builder() {
        return new GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder();
    }

    public static GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder builder(final GitLabArtifactCentralRepositoryDetailsPackagesFilter from) {
        return new GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder()
                .search(from.search())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .lastDownloadedBefore(from.lastDownloadedBefore())
                .sizeMin(from.sizeMin())
                .sizeMax(from.sizeMax());
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder lastDownloadedBefore(final Instant lastDownloadedBefore) {
        this.lastDownloadedBefore = lastDownloadedBefore;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder sizeMin(final BigInteger sizeMin) {
        this.sizeMin = sizeMin;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder sizeMax(final BigInteger sizeMax) {
        this.sizeMax = sizeMax;
        return this;
    }

    public GitLabArtifactCentralRepositoryDetailsPackagesFilter build() {
        return new GitLabArtifactCentralRepositoryDetailsPackagesFilter(search, createdAfter, createdBefore, lastDownloadedBefore, sizeMin, sizeMax);
    }
}
