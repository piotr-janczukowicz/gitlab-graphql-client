package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceSecretsManagerUnenrollInputBuilder {

    private String clientMutationId;
    private String namespacePath;

    private GitLabNamespaceSecretsManagerUnenrollInputBuilder() {}

    public static GitLabNamespaceSecretsManagerUnenrollInputBuilder builder() {
        return new GitLabNamespaceSecretsManagerUnenrollInputBuilder();
    }

    public static GitLabNamespaceSecretsManagerUnenrollInputBuilder builder(final GitLabNamespaceSecretsManagerUnenrollInput from) {
        return new GitLabNamespaceSecretsManagerUnenrollInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath());
    }

    public GitLabNamespaceSecretsManagerUnenrollInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNamespaceSecretsManagerUnenrollInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabNamespaceSecretsManagerUnenrollInput build() {
        return new GitLabNamespaceSecretsManagerUnenrollInput(clientMutationId, namespacePath);
    }
}
