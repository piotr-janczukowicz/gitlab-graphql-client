package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWikiPageSubscribeInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean subscribed;

    private GitLabWikiPageSubscribeInputBuilder() {}

    public static GitLabWikiPageSubscribeInputBuilder builder() {
        return new GitLabWikiPageSubscribeInputBuilder();
    }

    public static GitLabWikiPageSubscribeInputBuilder builder(final GitLabWikiPageSubscribeInput from) {
        return new GitLabWikiPageSubscribeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .subscribed(from.subscribed());
    }

    public GitLabWikiPageSubscribeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWikiPageSubscribeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWikiPageSubscribeInputBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabWikiPageSubscribeInput build() {
        return new GitLabWikiPageSubscribeInput(clientMutationId, id, subscribed);
    }
}
