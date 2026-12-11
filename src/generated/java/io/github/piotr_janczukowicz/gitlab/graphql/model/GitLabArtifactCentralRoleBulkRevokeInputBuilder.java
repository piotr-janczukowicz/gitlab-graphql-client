package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactCentralRoleBulkRevokeInputBuilder {

    private String clientMutationId;
    private List<GitLabArtifactCentralRoleRevocationInput> revocations;

    private GitLabArtifactCentralRoleBulkRevokeInputBuilder() {}

    public static GitLabArtifactCentralRoleBulkRevokeInputBuilder builder() {
        return new GitLabArtifactCentralRoleBulkRevokeInputBuilder();
    }

    public static GitLabArtifactCentralRoleBulkRevokeInputBuilder builder(final GitLabArtifactCentralRoleBulkRevokeInput from) {
        return new GitLabArtifactCentralRoleBulkRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .revocations(from.revocations());
    }

    public GitLabArtifactCentralRoleBulkRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRoleBulkRevokeInputBuilder revocations(final List<GitLabArtifactCentralRoleRevocationInput> revocations) {
        this.revocations = revocations;
        return this;
    }

    public GitLabArtifactCentralRoleBulkRevokeInput build() {
        return new GitLabArtifactCentralRoleBulkRevokeInput(clientMutationId, revocations);
    }
}
