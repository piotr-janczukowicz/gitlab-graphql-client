package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupTransferInputBuilder {

    private String clientMutationId;
    private String id;
    private String targetId;

    private GitLabGroupTransferInputBuilder() {}

    public static GitLabGroupTransferInputBuilder builder() {
        return new GitLabGroupTransferInputBuilder();
    }

    public static GitLabGroupTransferInputBuilder builder(final GitLabGroupTransferInput from) {
        return new GitLabGroupTransferInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .targetId(from.targetId());
    }

    public GitLabGroupTransferInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupTransferInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupTransferInputBuilder targetId(final String targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitLabGroupTransferInput build() {
        return new GitLabGroupTransferInput(clientMutationId, id, targetId);
    }
}
