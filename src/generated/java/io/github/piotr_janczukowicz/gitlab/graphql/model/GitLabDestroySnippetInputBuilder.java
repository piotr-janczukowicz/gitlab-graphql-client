package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroySnippetInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroySnippetInputBuilder() {}

    public static GitLabDestroySnippetInputBuilder builder() {
        return new GitLabDestroySnippetInputBuilder();
    }

    public static GitLabDestroySnippetInputBuilder builder(final GitLabDestroySnippetInput from) {
        return new GitLabDestroySnippetInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroySnippetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroySnippetInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroySnippetInput build() {
        return new GitLabDestroySnippetInput(clientMutationId, id);
    }
}
