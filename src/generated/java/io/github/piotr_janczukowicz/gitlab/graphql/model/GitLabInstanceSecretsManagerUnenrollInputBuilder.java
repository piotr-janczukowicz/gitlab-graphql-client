package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceSecretsManagerUnenrollInputBuilder {

    private String clientMutationId;

    private GitLabInstanceSecretsManagerUnenrollInputBuilder() {}

    public static GitLabInstanceSecretsManagerUnenrollInputBuilder builder() {
        return new GitLabInstanceSecretsManagerUnenrollInputBuilder();
    }

    public static GitLabInstanceSecretsManagerUnenrollInputBuilder builder(final GitLabInstanceSecretsManagerUnenrollInput from) {
        return new GitLabInstanceSecretsManagerUnenrollInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabInstanceSecretsManagerUnenrollInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceSecretsManagerUnenrollInput build() {
        return new GitLabInstanceSecretsManagerUnenrollInput(clientMutationId);
    }
}
