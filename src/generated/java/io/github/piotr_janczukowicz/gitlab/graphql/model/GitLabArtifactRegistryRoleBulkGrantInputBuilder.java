package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactRegistryRoleBulkGrantInputBuilder {

    private String clientMutationId;
    private List<GitLabArtifactRegistryRoleAssignmentInput> assignments;

    private GitLabArtifactRegistryRoleBulkGrantInputBuilder() {}

    public static GitLabArtifactRegistryRoleBulkGrantInputBuilder builder() {
        return new GitLabArtifactRegistryRoleBulkGrantInputBuilder();
    }

    public static GitLabArtifactRegistryRoleBulkGrantInputBuilder builder(final GitLabArtifactRegistryRoleBulkGrantInput from) {
        return new GitLabArtifactRegistryRoleBulkGrantInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assignments(from.assignments());
    }

    public GitLabArtifactRegistryRoleBulkGrantInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRoleBulkGrantInputBuilder assignments(final List<GitLabArtifactRegistryRoleAssignmentInput> assignments) {
        this.assignments = assignments;
        return this;
    }

    public GitLabArtifactRegistryRoleBulkGrantInput build() {
        return new GitLabArtifactRegistryRoleBulkGrantInput(clientMutationId, assignments);
    }
}
