package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectSecretsPermissionUpdateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private GitLabPrincipalInput principal;
    private List<GitLabSecretsManagementAction> actions;
    private LocalDate expiredAt;

    private GitLabProjectSecretsPermissionUpdateInputBuilder() {}

    public static GitLabProjectSecretsPermissionUpdateInputBuilder builder() {
        return new GitLabProjectSecretsPermissionUpdateInputBuilder();
    }

    public static GitLabProjectSecretsPermissionUpdateInputBuilder builder(final GitLabProjectSecretsPermissionUpdateInput from) {
        return new GitLabProjectSecretsPermissionUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .principal(from.principal())
                .actions(from.actions())
                .expiredAt(from.expiredAt());
    }

    public GitLabProjectSecretsPermissionUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecretsPermissionUpdateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSecretsPermissionUpdateInputBuilder principal(final GitLabPrincipalInput principal) {
        this.principal = principal;
        return this;
    }

    public GitLabProjectSecretsPermissionUpdateInputBuilder actions(final List<GitLabSecretsManagementAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitLabProjectSecretsPermissionUpdateInputBuilder expiredAt(final LocalDate expiredAt) {
        this.expiredAt = expiredAt;
        return this;
    }

    public GitLabProjectSecretsPermissionUpdateInput build() {
        return new GitLabProjectSecretsPermissionUpdateInput(clientMutationId, projectPath, principal, actions, expiredAt);
    }
}
