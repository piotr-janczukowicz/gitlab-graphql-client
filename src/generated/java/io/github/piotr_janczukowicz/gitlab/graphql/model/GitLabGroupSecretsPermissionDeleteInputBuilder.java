package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSecretsPermissionDeleteInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private GitLabPrincipalInput principal;

    private GitLabGroupSecretsPermissionDeleteInputBuilder() {}

    public static GitLabGroupSecretsPermissionDeleteInputBuilder builder() {
        return new GitLabGroupSecretsPermissionDeleteInputBuilder();
    }

    public static GitLabGroupSecretsPermissionDeleteInputBuilder builder(final GitLabGroupSecretsPermissionDeleteInput from) {
        return new GitLabGroupSecretsPermissionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .principal(from.principal());
    }

    public GitLabGroupSecretsPermissionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSecretsPermissionDeleteInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGroupSecretsPermissionDeleteInputBuilder principal(final GitLabPrincipalInput principal) {
        this.principal = principal;
        return this;
    }

    public GitLabGroupSecretsPermissionDeleteInput build() {
        return new GitLabGroupSecretsPermissionDeleteInput(clientMutationId, groupPath, principal);
    }
}
