package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceSettingsUpdateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private GitLabPipelineVariablesDefaultRoleType pipelineVariablesDefaultRole;

    private GitLabNamespaceSettingsUpdateInputBuilder() {}

    public static GitLabNamespaceSettingsUpdateInputBuilder builder() {
        return new GitLabNamespaceSettingsUpdateInputBuilder();
    }

    public static GitLabNamespaceSettingsUpdateInputBuilder builder(final GitLabNamespaceSettingsUpdateInput from) {
        return new GitLabNamespaceSettingsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .pipelineVariablesDefaultRole(from.pipelineVariablesDefaultRole());
    }

    public GitLabNamespaceSettingsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNamespaceSettingsUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabNamespaceSettingsUpdateInputBuilder pipelineVariablesDefaultRole(final GitLabPipelineVariablesDefaultRoleType pipelineVariablesDefaultRole) {
        this.pipelineVariablesDefaultRole = pipelineVariablesDefaultRole;
        return this;
    }

    public GitLabNamespaceSettingsUpdateInput build() {
        return new GitLabNamespaceSettingsUpdateInput(clientMutationId, fullPath, pipelineVariablesDefaultRole);
    }
}
