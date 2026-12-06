package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastSiteTokenCreateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String targetUrl;

    private GitLabDastSiteTokenCreateInputBuilder() {}

    public static GitLabDastSiteTokenCreateInputBuilder builder() {
        return new GitLabDastSiteTokenCreateInputBuilder();
    }

    public static GitLabDastSiteTokenCreateInputBuilder builder(final GitLabDastSiteTokenCreateInput from) {
        return new GitLabDastSiteTokenCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .targetUrl(from.targetUrl());
    }

    public GitLabDastSiteTokenCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastSiteTokenCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastSiteTokenCreateInputBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitLabDastSiteTokenCreateInput build() {
        return new GitLabDastSiteTokenCreateInput(clientMutationId, fullPath, targetUrl);
    }
}
