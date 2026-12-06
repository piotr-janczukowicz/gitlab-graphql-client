package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRoleRevocationInputBuilder {

    private String assigneeId;
    private String resourceId;

    private GitLabArtifactRegistryRoleRevocationInputBuilder() {}

    public static GitLabArtifactRegistryRoleRevocationInputBuilder builder() {
        return new GitLabArtifactRegistryRoleRevocationInputBuilder();
    }

    public static GitLabArtifactRegistryRoleRevocationInputBuilder builder(final GitLabArtifactRegistryRoleRevocationInput from) {
        return new GitLabArtifactRegistryRoleRevocationInputBuilder()
                .assigneeId(from.assigneeId())
                .resourceId(from.resourceId());
    }

    public GitLabArtifactRegistryRoleRevocationInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabArtifactRegistryRoleRevocationInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabArtifactRegistryRoleRevocationInput build() {
        return new GitLabArtifactRegistryRoleRevocationInput(assigneeId, resourceId);
    }
}
