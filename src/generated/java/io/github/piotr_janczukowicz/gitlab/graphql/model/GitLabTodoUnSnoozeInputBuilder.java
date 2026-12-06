package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTodoUnSnoozeInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTodoUnSnoozeInputBuilder() {}

    public static GitLabTodoUnSnoozeInputBuilder builder() {
        return new GitLabTodoUnSnoozeInputBuilder();
    }

    public static GitLabTodoUnSnoozeInputBuilder builder(final GitLabTodoUnSnoozeInput from) {
        return new GitLabTodoUnSnoozeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTodoUnSnoozeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoUnSnoozeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTodoUnSnoozeInput build() {
        return new GitLabTodoUnSnoozeInput(clientMutationId, id);
    }
}
