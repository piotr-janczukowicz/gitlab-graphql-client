package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRoleGrantInputBuilder {

    private String clientMutationId;
    private String assigneeId;
    private String resourceId;
    private GitLabArtifactCentralRole role;

    private GitLabArtifactCentralRoleGrantInputBuilder() {}

    public static GitLabArtifactCentralRoleGrantInputBuilder builder() {
        return new GitLabArtifactCentralRoleGrantInputBuilder();
    }

    public static GitLabArtifactCentralRoleGrantInputBuilder builder(final GitLabArtifactCentralRoleGrantInput from) {
        return new GitLabArtifactCentralRoleGrantInputBuilder()
                .clientMutationId(from.clientMutationId())
                .assigneeId(from.assigneeId())
                .resourceId(from.resourceId())
                .role(from.role());
    }

    public GitLabArtifactCentralRoleGrantInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRoleGrantInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabArtifactCentralRoleGrantInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabArtifactCentralRoleGrantInputBuilder role(final GitLabArtifactCentralRole role) {
        this.role = role;
        return this;
    }

    public GitLabArtifactCentralRoleGrantInput build() {
        return new GitLabArtifactCentralRoleGrantInput(clientMutationId, assigneeId, resourceId, role);
    }
}
