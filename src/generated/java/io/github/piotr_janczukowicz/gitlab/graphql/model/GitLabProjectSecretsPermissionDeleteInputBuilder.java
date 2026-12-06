package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecretsPermissionDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private GitLabPrincipalInput principal;

    private GitLabProjectSecretsPermissionDeleteInputBuilder() {}

    public static GitLabProjectSecretsPermissionDeleteInputBuilder builder() {
        return new GitLabProjectSecretsPermissionDeleteInputBuilder();
    }

    public static GitLabProjectSecretsPermissionDeleteInputBuilder builder(final GitLabProjectSecretsPermissionDeleteInput from) {
        return new GitLabProjectSecretsPermissionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .principal(from.principal());
    }

    public GitLabProjectSecretsPermissionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecretsPermissionDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSecretsPermissionDeleteInputBuilder principal(final GitLabPrincipalInput principal) {
        this.principal = principal;
        return this;
    }

    public GitLabProjectSecretsPermissionDeleteInput build() {
        return new GitLabProjectSecretsPermissionDeleteInput(clientMutationId, projectPath, principal);
    }
}
