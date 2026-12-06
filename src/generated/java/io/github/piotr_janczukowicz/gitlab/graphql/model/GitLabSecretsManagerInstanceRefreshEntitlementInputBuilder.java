package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder {

    private String clientMutationId;

    private GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder() {}

    public static GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder builder() {
        return new GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder();
    }

    public static GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder builder(final GitLabSecretsManagerInstanceRefreshEntitlementInput from) {
        return new GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabSecretsManagerInstanceRefreshEntitlementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecretsManagerInstanceRefreshEntitlementInput build() {
        return new GitLabSecretsManagerInstanceRefreshEntitlementInput(clientMutationId);
    }
}
