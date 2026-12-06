package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJobCancelInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabJobCancelInputBuilder() {}

    public static GitLabJobCancelInputBuilder builder() {
        return new GitLabJobCancelInputBuilder();
    }

    public static GitLabJobCancelInputBuilder builder(final GitLabJobCancelInput from) {
        return new GitLabJobCancelInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabJobCancelInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabJobCancelInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabJobCancelInput build() {
        return new GitLabJobCancelInput(clientMutationId, id);
    }
}
