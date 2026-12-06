package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceSecretsManagerEnrollInputBuilder {

    private String clientMutationId;
    private String namespacePath;

    private GitLabNamespaceSecretsManagerEnrollInputBuilder() {}

    public static GitLabNamespaceSecretsManagerEnrollInputBuilder builder() {
        return new GitLabNamespaceSecretsManagerEnrollInputBuilder();
    }

    public static GitLabNamespaceSecretsManagerEnrollInputBuilder builder(final GitLabNamespaceSecretsManagerEnrollInput from) {
        return new GitLabNamespaceSecretsManagerEnrollInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath());
    }

    public GitLabNamespaceSecretsManagerEnrollInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNamespaceSecretsManagerEnrollInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabNamespaceSecretsManagerEnrollInput build() {
        return new GitLabNamespaceSecretsManagerEnrollInput(clientMutationId, namespacePath);
    }
}
