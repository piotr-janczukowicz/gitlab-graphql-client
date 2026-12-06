package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVerifiedNamespaceCreateInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private GitLabCiCatalogResourceVerificationLevel verificationLevel;

    private GitLabVerifiedNamespaceCreateInputBuilder() {}

    public static GitLabVerifiedNamespaceCreateInputBuilder builder() {
        return new GitLabVerifiedNamespaceCreateInputBuilder();
    }

    public static GitLabVerifiedNamespaceCreateInputBuilder builder(final GitLabVerifiedNamespaceCreateInput from) {
        return new GitLabVerifiedNamespaceCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .verificationLevel(from.verificationLevel());
    }

    public GitLabVerifiedNamespaceCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabVerifiedNamespaceCreateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabVerifiedNamespaceCreateInputBuilder verificationLevel(final GitLabCiCatalogResourceVerificationLevel verificationLevel) {
        this.verificationLevel = verificationLevel;
        return this;
    }

    public GitLabVerifiedNamespaceCreateInput build() {
        return new GitLabVerifiedNamespaceCreateInput(clientMutationId, namespacePath, verificationLevel);
    }
}
