package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceSecretsManagerEnrollInputBuilder {

    private String clientMutationId;

    private GitLabInstanceSecretsManagerEnrollInputBuilder() {}

    public static GitLabInstanceSecretsManagerEnrollInputBuilder builder() {
        return new GitLabInstanceSecretsManagerEnrollInputBuilder();
    }

    public static GitLabInstanceSecretsManagerEnrollInputBuilder builder(final GitLabInstanceSecretsManagerEnrollInput from) {
        return new GitLabInstanceSecretsManagerEnrollInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabInstanceSecretsManagerEnrollInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceSecretsManagerEnrollInput build() {
        return new GitLabInstanceSecretsManagerEnrollInput(clientMutationId);
    }
}
