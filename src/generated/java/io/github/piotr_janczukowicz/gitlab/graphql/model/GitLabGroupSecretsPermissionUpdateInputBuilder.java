package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupSecretsPermissionUpdateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private GitLabPrincipalInput principal;
    private List<GitLabSecretsManagementAction> actions;
    private LocalDate expiredAt;

    private GitLabGroupSecretsPermissionUpdateInputBuilder() {}

    public static GitLabGroupSecretsPermissionUpdateInputBuilder builder() {
        return new GitLabGroupSecretsPermissionUpdateInputBuilder();
    }

    public static GitLabGroupSecretsPermissionUpdateInputBuilder builder(final GitLabGroupSecretsPermissionUpdateInput from) {
        return new GitLabGroupSecretsPermissionUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .principal(from.principal())
                .actions(from.actions())
                .expiredAt(from.expiredAt());
    }

    public GitLabGroupSecretsPermissionUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSecretsPermissionUpdateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGroupSecretsPermissionUpdateInputBuilder principal(final GitLabPrincipalInput principal) {
        this.principal = principal;
        return this;
    }

    public GitLabGroupSecretsPermissionUpdateInputBuilder actions(final List<GitLabSecretsManagementAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitLabGroupSecretsPermissionUpdateInputBuilder expiredAt(final LocalDate expiredAt) {
        this.expiredAt = expiredAt;
        return this;
    }

    public GitLabGroupSecretsPermissionUpdateInput build() {
        return new GitLabGroupSecretsPermissionUpdateInput(clientMutationId, groupPath, principal, actions, expiredAt);
    }
}
