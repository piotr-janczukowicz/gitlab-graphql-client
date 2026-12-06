package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserSetNamespaceCommitEmailInputBuilder {

    private String clientMutationId;
    private String namespaceId;
    private String emailId;

    private GitLabUserSetNamespaceCommitEmailInputBuilder() {}

    public static GitLabUserSetNamespaceCommitEmailInputBuilder builder() {
        return new GitLabUserSetNamespaceCommitEmailInputBuilder();
    }

    public static GitLabUserSetNamespaceCommitEmailInputBuilder builder(final GitLabUserSetNamespaceCommitEmailInput from) {
        return new GitLabUserSetNamespaceCommitEmailInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceId(from.namespaceId())
                .emailId(from.emailId());
    }

    public GitLabUserSetNamespaceCommitEmailInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserSetNamespaceCommitEmailInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabUserSetNamespaceCommitEmailInputBuilder emailId(final String emailId) {
        this.emailId = emailId;
        return this;
    }

    public GitLabUserSetNamespaceCommitEmailInput build() {
        return new GitLabUserSetNamespaceCommitEmailInput(clientMutationId, namespaceId, emailId);
    }
}
