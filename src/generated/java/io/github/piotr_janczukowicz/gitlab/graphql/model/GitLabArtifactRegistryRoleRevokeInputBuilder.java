package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRoleRevokeInputBuilder {

    private String clientMutationId;
    private String assigneeId;
    private String resourceId;

    private GitLabArtifactRegistryRoleRevokeInputBuilder() {}

    public static GitLabArtifactRegistryRoleRevokeInputBuilder builder() {
        return new GitLabArtifactRegistryRoleRevokeInputBuilder();
    }

    public static GitLabArtifactRegistryRoleRevokeInputBuilder builder(final GitLabArtifactRegistryRoleRevokeInput from) {
        return new GitLabArtifactRegistryRoleRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assigneeId(from.assigneeId())
                .resourceId(from.resourceId());
    }

    public GitLabArtifactRegistryRoleRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRoleRevokeInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabArtifactRegistryRoleRevokeInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabArtifactRegistryRoleRevokeInput build() {
        return new GitLabArtifactRegistryRoleRevokeInput(clientMutationId, assigneeId, resourceId);
    }
}
