package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPersonalAccessTokenRevokeInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPersonalAccessTokenRevokeInputBuilder() {}

    public static GitLabPersonalAccessTokenRevokeInputBuilder builder() {
        return new GitLabPersonalAccessTokenRevokeInputBuilder();
    }

    public static GitLabPersonalAccessTokenRevokeInputBuilder builder(final GitLabPersonalAccessTokenRevokeInput from) {
        return new GitLabPersonalAccessTokenRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPersonalAccessTokenRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPersonalAccessTokenRevokeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPersonalAccessTokenRevokeInput build() {
        return new GitLabPersonalAccessTokenRevokeInput(clientMutationId, id);
    }
}
