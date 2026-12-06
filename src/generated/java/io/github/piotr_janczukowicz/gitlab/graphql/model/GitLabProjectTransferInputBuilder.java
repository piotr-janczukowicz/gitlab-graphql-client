package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTransferInputBuilder {

    private String clientMutationId;
    private String id;
    private String namespaceId;

    private GitLabProjectTransferInputBuilder() {}

    public static GitLabProjectTransferInputBuilder builder() {
        return new GitLabProjectTransferInputBuilder();
    }

    public static GitLabProjectTransferInputBuilder builder(final GitLabProjectTransferInput from) {
        return new GitLabProjectTransferInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .namespaceId(from.namespaceId());
    }

    public GitLabProjectTransferInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectTransferInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectTransferInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabProjectTransferInput build() {
        return new GitLabProjectTransferInput(clientMutationId, id, namespaceId);
    }
}
