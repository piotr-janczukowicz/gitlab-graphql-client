package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSubscriptionCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String upstreamPath;

    private GitLabProjectSubscriptionCreateInputBuilder() {}

    public static GitLabProjectSubscriptionCreateInputBuilder builder() {
        return new GitLabProjectSubscriptionCreateInputBuilder();
    }

    public static GitLabProjectSubscriptionCreateInputBuilder builder(final GitLabProjectSubscriptionCreateInput from) {
        return new GitLabProjectSubscriptionCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .upstreamPath(from.upstreamPath());
    }

    public GitLabProjectSubscriptionCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSubscriptionCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSubscriptionCreateInputBuilder upstreamPath(final String upstreamPath) {
        this.upstreamPath = upstreamPath;
        return this;
    }

    public GitLabProjectSubscriptionCreateInput build() {
        return new GitLabProjectSubscriptionCreateInput(clientMutationId, projectPath, upstreamPath);
    }
}
