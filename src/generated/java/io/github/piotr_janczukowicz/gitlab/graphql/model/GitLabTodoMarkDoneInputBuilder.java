package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTodoMarkDoneInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTodoMarkDoneInputBuilder() {}

    public static GitLabTodoMarkDoneInputBuilder builder() {
        return new GitLabTodoMarkDoneInputBuilder();
    }

    public static GitLabTodoMarkDoneInputBuilder builder(final GitLabTodoMarkDoneInput from) {
        return new GitLabTodoMarkDoneInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTodoMarkDoneInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoMarkDoneInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTodoMarkDoneInput build() {
        return new GitLabTodoMarkDoneInput(clientMutationId, id);
    }
}
