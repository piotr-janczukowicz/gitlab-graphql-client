package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityPolicyProjectUnassignInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String projectPath;

    private GitLabSecurityPolicyProjectUnassignInputBuilder() {}

    public static GitLabSecurityPolicyProjectUnassignInputBuilder builder() {
        return new GitLabSecurityPolicyProjectUnassignInputBuilder();
    }

    public static GitLabSecurityPolicyProjectUnassignInputBuilder builder(final GitLabSecurityPolicyProjectUnassignInput from) {
        return new GitLabSecurityPolicyProjectUnassignInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .projectPath(from.projectPath());
    }

    public GitLabSecurityPolicyProjectUnassignInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityPolicyProjectUnassignInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabSecurityPolicyProjectUnassignInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityPolicyProjectUnassignInput build() {
        return new GitLabSecurityPolicyProjectUnassignInput(clientMutationId, fullPath, projectPath);
    }
}
