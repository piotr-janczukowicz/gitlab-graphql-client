package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRoleAssignmentInputBuilder {

    private String assigneeId;
    private String resourceId;
    private GitLabArtifactCentralRole role;

    private GitLabArtifactCentralRoleAssignmentInputBuilder() {}

    public static GitLabArtifactCentralRoleAssignmentInputBuilder builder() {
        return new GitLabArtifactCentralRoleAssignmentInputBuilder();
    }

    public static GitLabArtifactCentralRoleAssignmentInputBuilder builder(final GitLabArtifactCentralRoleAssignmentInput from) {
        return new GitLabArtifactCentralRoleAssignmentInputBuilder()
                .assigneeId(from.assigneeId())
                .resourceId(from.resourceId())
                .role(from.role());
    }

    public GitLabArtifactCentralRoleAssignmentInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabArtifactCentralRoleAssignmentInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabArtifactCentralRoleAssignmentInputBuilder role(final GitLabArtifactCentralRole role) {
        this.role = role;
        return this;
    }

    public GitLabArtifactCentralRoleAssignmentInput build() {
        return new GitLabArtifactCentralRoleAssignmentInput(assigneeId, resourceId, role);
    }
}
