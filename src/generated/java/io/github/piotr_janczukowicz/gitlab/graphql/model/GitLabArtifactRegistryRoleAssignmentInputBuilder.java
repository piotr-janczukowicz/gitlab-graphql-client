package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRoleAssignmentInputBuilder {

    private String assigneeId;
    private String resourceId;
    private GitLabArtifactRegistryRole role;

    private GitLabArtifactRegistryRoleAssignmentInputBuilder() {}

    public static GitLabArtifactRegistryRoleAssignmentInputBuilder builder() {
        return new GitLabArtifactRegistryRoleAssignmentInputBuilder();
    }

    public static GitLabArtifactRegistryRoleAssignmentInputBuilder builder(final GitLabArtifactRegistryRoleAssignmentInput from) {
        return new GitLabArtifactRegistryRoleAssignmentInputBuilder()
                .assigneeId(from.assigneeId())
                .resourceId(from.resourceId())
                .role(from.role());
    }

    public GitLabArtifactRegistryRoleAssignmentInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabArtifactRegistryRoleAssignmentInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabArtifactRegistryRoleAssignmentInputBuilder role(final GitLabArtifactRegistryRole role) {
        this.role = role;
        return this;
    }

    public GitLabArtifactRegistryRoleAssignmentInput build() {
        return new GitLabArtifactRegistryRoleAssignmentInput(assigneeId, resourceId, role);
    }
}
