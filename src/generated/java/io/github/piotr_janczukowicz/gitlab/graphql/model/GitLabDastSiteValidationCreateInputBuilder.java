package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastSiteValidationCreateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String dastSiteTokenId;
    private String validationPath;
    private GitLabDastSiteValidationStrategyEnum strategy;

    private GitLabDastSiteValidationCreateInputBuilder() {}

    public static GitLabDastSiteValidationCreateInputBuilder builder() {
        return new GitLabDastSiteValidationCreateInputBuilder();
    }

    public static GitLabDastSiteValidationCreateInputBuilder builder(final GitLabDastSiteValidationCreateInput from) {
        return new GitLabDastSiteValidationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .dastSiteTokenId(from.dastSiteTokenId())
                .validationPath(from.validationPath())
                .strategy(from.strategy());
    }

    public GitLabDastSiteValidationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastSiteValidationCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastSiteValidationCreateInputBuilder dastSiteTokenId(final String dastSiteTokenId) {
        this.dastSiteTokenId = dastSiteTokenId;
        return this;
    }

    public GitLabDastSiteValidationCreateInputBuilder validationPath(final String validationPath) {
        this.validationPath = validationPath;
        return this;
    }

    public GitLabDastSiteValidationCreateInputBuilder strategy(final GitLabDastSiteValidationStrategyEnum strategy) {
        this.strategy = strategy;
        return this;
    }

    public GitLabDastSiteValidationCreateInput build() {
        return new GitLabDastSiteValidationCreateInput(clientMutationId, fullPath, dastSiteTokenId, validationPath, strategy);
    }
}
