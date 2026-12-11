package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabArtifactCentralRoleBulkGrantInputBuilder {

    private String clientMutationId;
    private List<GitLabArtifactCentralRoleAssignmentInput> assignments;

    private GitLabArtifactCentralRoleBulkGrantInputBuilder() {}

    public static GitLabArtifactCentralRoleBulkGrantInputBuilder builder() {
        return new GitLabArtifactCentralRoleBulkGrantInputBuilder();
    }

    public static GitLabArtifactCentralRoleBulkGrantInputBuilder builder(final GitLabArtifactCentralRoleBulkGrantInput from) {
        return new GitLabArtifactCentralRoleBulkGrantInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assignments(from.assignments());
    }

    public GitLabArtifactCentralRoleBulkGrantInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRoleBulkGrantInputBuilder assignments(final List<GitLabArtifactCentralRoleAssignmentInput> assignments) {
        this.assignments = assignments;
        return this;
    }

    public GitLabArtifactCentralRoleBulkGrantInput build() {
        return new GitLabArtifactCentralRoleBulkGrantInput(clientMutationId, assignments);
    }
}
