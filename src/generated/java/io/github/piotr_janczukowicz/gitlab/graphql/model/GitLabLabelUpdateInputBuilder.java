package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLabelUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean archived;

    private GitLabLabelUpdateInputBuilder() {}

    public static GitLabLabelUpdateInputBuilder builder() {
        return new GitLabLabelUpdateInputBuilder();
    }

    public static GitLabLabelUpdateInputBuilder builder(final GitLabLabelUpdateInput from) {
        return new GitLabLabelUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .archived(from.archived());
    }

    public GitLabLabelUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLabelUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabLabelUpdateInputBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabLabelUpdateInput build() {
        return new GitLabLabelUpdateInput(clientMutationId, id, archived);
    }
}
