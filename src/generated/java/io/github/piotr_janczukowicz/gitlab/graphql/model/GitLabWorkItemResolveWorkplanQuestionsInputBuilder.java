package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemResolveWorkplanQuestionsInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemResolveWorkplanQuestionsInputBuilder() {}

    public static GitLabWorkItemResolveWorkplanQuestionsInputBuilder builder() {
        return new GitLabWorkItemResolveWorkplanQuestionsInputBuilder();
    }

    public static GitLabWorkItemResolveWorkplanQuestionsInputBuilder builder(final GitLabWorkItemResolveWorkplanQuestionsInput from) {
        return new GitLabWorkItemResolveWorkplanQuestionsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemResolveWorkplanQuestionsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemResolveWorkplanQuestionsInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemResolveWorkplanQuestionsInput build() {
        return new GitLabWorkItemResolveWorkplanQuestionsInput(clientMutationId, id);
    }
}
