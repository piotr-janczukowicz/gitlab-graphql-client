package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityPolicyProjectCreateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String projectPath;

    private GitLabSecurityPolicyProjectCreateInputBuilder() {}

    public static GitLabSecurityPolicyProjectCreateInputBuilder builder() {
        return new GitLabSecurityPolicyProjectCreateInputBuilder();
    }

    public static GitLabSecurityPolicyProjectCreateInputBuilder builder(final GitLabSecurityPolicyProjectCreateInput from) {
        return new GitLabSecurityPolicyProjectCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .projectPath(from.projectPath());
    }

    public GitLabSecurityPolicyProjectCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityPolicyProjectCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabSecurityPolicyProjectCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityPolicyProjectCreateInput build() {
        return new GitLabSecurityPolicyProjectCreateInput(clientMutationId, fullPath, projectPath);
    }
}
