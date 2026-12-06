package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecretsManagerInstanceEnableAddOnInputBuilder {

    private String clientMutationId;

    private GitLabSecretsManagerInstanceEnableAddOnInputBuilder() {}

    public static GitLabSecretsManagerInstanceEnableAddOnInputBuilder builder() {
        return new GitLabSecretsManagerInstanceEnableAddOnInputBuilder();
    }

    public static GitLabSecretsManagerInstanceEnableAddOnInputBuilder builder(final GitLabSecretsManagerInstanceEnableAddOnInput from) {
        return new GitLabSecretsManagerInstanceEnableAddOnInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabSecretsManagerInstanceEnableAddOnInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecretsManagerInstanceEnableAddOnInput build() {
        return new GitLabSecretsManagerInstanceEnableAddOnInput(clientMutationId);
    }
}
