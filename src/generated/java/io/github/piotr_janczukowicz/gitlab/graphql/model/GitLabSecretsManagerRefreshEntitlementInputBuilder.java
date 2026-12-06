package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecretsManagerRefreshEntitlementInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabSecretsManagerRefreshEntitlementInputBuilder() {}

    public static GitLabSecretsManagerRefreshEntitlementInputBuilder builder() {
        return new GitLabSecretsManagerRefreshEntitlementInputBuilder();
    }

    public static GitLabSecretsManagerRefreshEntitlementInputBuilder builder(final GitLabSecretsManagerRefreshEntitlementInput from) {
        return new GitLabSecretsManagerRefreshEntitlementInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabSecretsManagerRefreshEntitlementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecretsManagerRefreshEntitlementInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabSecretsManagerRefreshEntitlementInput build() {
        return new GitLabSecretsManagerRefreshEntitlementInput(clientMutationId, groupPath);
    }
}
