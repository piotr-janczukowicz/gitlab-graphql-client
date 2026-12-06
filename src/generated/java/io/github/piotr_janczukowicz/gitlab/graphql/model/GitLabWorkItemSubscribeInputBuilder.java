package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSubscribeInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean subscribed;

    private GitLabWorkItemSubscribeInputBuilder() {}

    public static GitLabWorkItemSubscribeInputBuilder builder() {
        return new GitLabWorkItemSubscribeInputBuilder();
    }

    public static GitLabWorkItemSubscribeInputBuilder builder(final GitLabWorkItemSubscribeInput from) {
        return new GitLabWorkItemSubscribeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .subscribed(from.subscribed());
    }

    public GitLabWorkItemSubscribeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSubscribeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemSubscribeInputBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabWorkItemSubscribeInput build() {
        return new GitLabWorkItemSubscribeInput(clientMutationId, id, subscribed);
    }
}
