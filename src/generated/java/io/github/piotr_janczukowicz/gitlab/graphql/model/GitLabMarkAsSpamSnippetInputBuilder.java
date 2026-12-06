package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMarkAsSpamSnippetInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMarkAsSpamSnippetInputBuilder() {}

    public static GitLabMarkAsSpamSnippetInputBuilder builder() {
        return new GitLabMarkAsSpamSnippetInputBuilder();
    }

    public static GitLabMarkAsSpamSnippetInputBuilder builder(final GitLabMarkAsSpamSnippetInput from) {
        return new GitLabMarkAsSpamSnippetInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMarkAsSpamSnippetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMarkAsSpamSnippetInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMarkAsSpamSnippetInput build() {
        return new GitLabMarkAsSpamSnippetInput(clientMutationId, id);
    }
}
