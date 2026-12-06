package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactRegistryRoleBulkRevokeInputBuilder {

    private String clientMutationId;
    private List<GitLabArtifactRegistryRoleRevocationInput> revocations;

    private GitLabArtifactRegistryRoleBulkRevokeInputBuilder() {}

    public static GitLabArtifactRegistryRoleBulkRevokeInputBuilder builder() {
        return new GitLabArtifactRegistryRoleBulkRevokeInputBuilder();
    }

    public static GitLabArtifactRegistryRoleBulkRevokeInputBuilder builder(final GitLabArtifactRegistryRoleBulkRevokeInput from) {
        return new GitLabArtifactRegistryRoleBulkRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .revocations(from.revocations());
    }

    public GitLabArtifactRegistryRoleBulkRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRoleBulkRevokeInputBuilder revocations(final List<GitLabArtifactRegistryRoleRevocationInput> revocations) {
        this.revocations = revocations;
        return this;
    }

    public GitLabArtifactRegistryRoleBulkRevokeInput build() {
        return new GitLabArtifactRegistryRoleBulkRevokeInput(clientMutationId, revocations);
    }
}
