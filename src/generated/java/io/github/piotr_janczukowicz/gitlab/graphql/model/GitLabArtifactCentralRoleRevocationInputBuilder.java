package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRoleRevocationInputBuilder {

    private String assigneeId;
    private String resourceId;

    private GitLabArtifactCentralRoleRevocationInputBuilder() {}

    public static GitLabArtifactCentralRoleRevocationInputBuilder builder() {
        return new GitLabArtifactCentralRoleRevocationInputBuilder();
    }

    public static GitLabArtifactCentralRoleRevocationInputBuilder builder(final GitLabArtifactCentralRoleRevocationInput from) {
        return new GitLabArtifactCentralRoleRevocationInputBuilder()
                .assigneeId(from.assigneeId())
                .resourceId(from.resourceId());
    }

    public GitLabArtifactCentralRoleRevocationInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabArtifactCentralRoleRevocationInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabArtifactCentralRoleRevocationInput build() {
        return new GitLabArtifactCentralRoleRevocationInput(assigneeId, resourceId);
    }
}
