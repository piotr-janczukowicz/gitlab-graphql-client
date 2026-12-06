package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityPolicyProjectAssignInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String projectPath;
    private String securityPolicyProjectId;

    private GitLabSecurityPolicyProjectAssignInputBuilder() {}

    public static GitLabSecurityPolicyProjectAssignInputBuilder builder() {
        return new GitLabSecurityPolicyProjectAssignInputBuilder();
    }

    public static GitLabSecurityPolicyProjectAssignInputBuilder builder(final GitLabSecurityPolicyProjectAssignInput from) {
        return new GitLabSecurityPolicyProjectAssignInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .projectPath(from.projectPath())
                .securityPolicyProjectId(from.securityPolicyProjectId());
    }

    public GitLabSecurityPolicyProjectAssignInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityPolicyProjectAssignInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabSecurityPolicyProjectAssignInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityPolicyProjectAssignInputBuilder securityPolicyProjectId(final String securityPolicyProjectId) {
        this.securityPolicyProjectId = securityPolicyProjectId;
        return this;
    }

    public GitLabSecurityPolicyProjectAssignInput build() {
        return new GitLabSecurityPolicyProjectAssignInput(clientMutationId, fullPath, projectPath, securityPolicyProjectId);
    }
}
