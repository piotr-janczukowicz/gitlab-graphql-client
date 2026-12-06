package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastOnDemandScanCreateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String dastSiteProfileId;
    private String dastScannerProfileId;

    private GitLabDastOnDemandScanCreateInputBuilder() {}

    public static GitLabDastOnDemandScanCreateInputBuilder builder() {
        return new GitLabDastOnDemandScanCreateInputBuilder();
    }

    public static GitLabDastOnDemandScanCreateInputBuilder builder(final GitLabDastOnDemandScanCreateInput from) {
        return new GitLabDastOnDemandScanCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .dastSiteProfileId(from.dastSiteProfileId())
                .dastScannerProfileId(from.dastScannerProfileId());
    }

    public GitLabDastOnDemandScanCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastOnDemandScanCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastOnDemandScanCreateInputBuilder dastSiteProfileId(final String dastSiteProfileId) {
        this.dastSiteProfileId = dastSiteProfileId;
        return this;
    }

    public GitLabDastOnDemandScanCreateInputBuilder dastScannerProfileId(final String dastScannerProfileId) {
        this.dastScannerProfileId = dastScannerProfileId;
        return this;
    }

    public GitLabDastOnDemandScanCreateInput build() {
        return new GitLabDastOnDemandScanCreateInput(clientMutationId, fullPath, dastSiteProfileId, dastScannerProfileId);
    }
}
