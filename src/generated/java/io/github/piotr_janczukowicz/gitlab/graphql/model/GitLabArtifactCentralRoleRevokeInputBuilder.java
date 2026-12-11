package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRoleRevokeInputBuilder {

    private String clientMutationId;
    private String assigneeId;
    private String resourceId;

    private GitLabArtifactCentralRoleRevokeInputBuilder() {}

    public static GitLabArtifactCentralRoleRevokeInputBuilder builder() {
        return new GitLabArtifactCentralRoleRevokeInputBuilder();
    }

    public static GitLabArtifactCentralRoleRevokeInputBuilder builder(final GitLabArtifactCentralRoleRevokeInput from) {
        return new GitLabArtifactCentralRoleRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assigneeId(from.assigneeId())
                .resourceId(from.resourceId());
    }

    public GitLabArtifactCentralRoleRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRoleRevokeInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabArtifactCentralRoleRevokeInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabArtifactCentralRoleRevokeInput build() {
        return new GitLabArtifactCentralRoleRevokeInput(clientMutationId, assigneeId, resourceId);
    }
}
