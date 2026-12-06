package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemGenerateWorkplanInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemGenerateWorkplanInputBuilder() {}

    public static GitLabWorkItemGenerateWorkplanInputBuilder builder() {
        return new GitLabWorkItemGenerateWorkplanInputBuilder();
    }

    public static GitLabWorkItemGenerateWorkplanInputBuilder builder(final GitLabWorkItemGenerateWorkplanInput from) {
        return new GitLabWorkItemGenerateWorkplanInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemGenerateWorkplanInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemGenerateWorkplanInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemGenerateWorkplanInput build() {
        return new GitLabWorkItemGenerateWorkplanInput(clientMutationId, id);
    }
}
