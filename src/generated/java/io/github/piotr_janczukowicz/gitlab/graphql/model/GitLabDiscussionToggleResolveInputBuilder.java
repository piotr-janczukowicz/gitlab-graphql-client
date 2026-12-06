package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDiscussionToggleResolveInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean resolve;

    private GitLabDiscussionToggleResolveInputBuilder() {}

    public static GitLabDiscussionToggleResolveInputBuilder builder() {
        return new GitLabDiscussionToggleResolveInputBuilder();
    }

    public static GitLabDiscussionToggleResolveInputBuilder builder(final GitLabDiscussionToggleResolveInput from) {
        return new GitLabDiscussionToggleResolveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .resolve(from.resolve());
    }

    public GitLabDiscussionToggleResolveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDiscussionToggleResolveInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDiscussionToggleResolveInputBuilder resolve(final Boolean resolve) {
        this.resolve = resolve;
        return this;
    }

    public GitLabDiscussionToggleResolveInput build() {
        return new GitLabDiscussionToggleResolveInput(clientMutationId, id, resolve);
    }
}
