package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityPolicyProjectCreateAsyncInputBuilder {

    private String clientMutationId;
    private String fullPath;

    private GitLabSecurityPolicyProjectCreateAsyncInputBuilder() {}

    public static GitLabSecurityPolicyProjectCreateAsyncInputBuilder builder() {
        return new GitLabSecurityPolicyProjectCreateAsyncInputBuilder();
    }

    public static GitLabSecurityPolicyProjectCreateAsyncInputBuilder builder(final GitLabSecurityPolicyProjectCreateAsyncInput from) {
        return new GitLabSecurityPolicyProjectCreateAsyncInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath());
    }

    public GitLabSecurityPolicyProjectCreateAsyncInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityPolicyProjectCreateAsyncInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabSecurityPolicyProjectCreateAsyncInput build() {
        return new GitLabSecurityPolicyProjectCreateAsyncInput(clientMutationId, fullPath);
    }
}
