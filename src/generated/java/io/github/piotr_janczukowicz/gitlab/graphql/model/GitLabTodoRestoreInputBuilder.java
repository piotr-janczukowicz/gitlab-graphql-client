package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTodoRestoreInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTodoRestoreInputBuilder() {}

    public static GitLabTodoRestoreInputBuilder builder() {
        return new GitLabTodoRestoreInputBuilder();
    }

    public static GitLabTodoRestoreInputBuilder builder(final GitLabTodoRestoreInput from) {
        return new GitLabTodoRestoreInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTodoRestoreInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoRestoreInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTodoRestoreInput build() {
        return new GitLabTodoRestoreInput(clientMutationId, id);
    }
}
