package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastSiteValidationRevokeInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String normalizedTargetUrl;

    private GitLabDastSiteValidationRevokeInputBuilder() {}

    public static GitLabDastSiteValidationRevokeInputBuilder builder() {
        return new GitLabDastSiteValidationRevokeInputBuilder();
    }

    public static GitLabDastSiteValidationRevokeInputBuilder builder(final GitLabDastSiteValidationRevokeInput from) {
        return new GitLabDastSiteValidationRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .normalizedTargetUrl(from.normalizedTargetUrl());
    }

    public GitLabDastSiteValidationRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastSiteValidationRevokeInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastSiteValidationRevokeInputBuilder normalizedTargetUrl(final String normalizedTargetUrl) {
        this.normalizedTargetUrl = normalizedTargetUrl;
        return this;
    }

    public GitLabDastSiteValidationRevokeInput build() {
        return new GitLabDastSiteValidationRevokeInput(clientMutationId, fullPath, normalizedTargetUrl);
    }
}
