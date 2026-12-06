package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRoleGrantInputBuilder {

    private String clientMutationId;
    private String assigneeId;
    private String resourceId;
    private GitLabArtifactRegistryRole role;

    private GitLabArtifactRegistryRoleGrantInputBuilder() {}

    public static GitLabArtifactRegistryRoleGrantInputBuilder builder() {
        return new GitLabArtifactRegistryRoleGrantInputBuilder();
    }

    public static GitLabArtifactRegistryRoleGrantInputBuilder builder(final GitLabArtifactRegistryRoleGrantInput from) {
        return new GitLabArtifactRegistryRoleGrantInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assigneeId(from.assigneeId())
                .resourceId(from.resourceId())
                .role(from.role());
    }

    public GitLabArtifactRegistryRoleGrantInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRoleGrantInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabArtifactRegistryRoleGrantInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabArtifactRegistryRoleGrantInputBuilder role(final GitLabArtifactRegistryRole role) {
        this.role = role;
        return this;
    }

    public GitLabArtifactRegistryRoleGrantInput build() {
        return new GitLabArtifactRegistryRoleGrantInput(clientMutationId, assigneeId, resourceId, role);
    }
}
