package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTimelineEventDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTimelineEventDestroyInputBuilder() {}

    public static GitLabTimelineEventDestroyInputBuilder builder() {
        return new GitLabTimelineEventDestroyInputBuilder();
    }

    public static GitLabTimelineEventDestroyInputBuilder builder(final GitLabTimelineEventDestroyInput from) {
        return new GitLabTimelineEventDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTimelineEventDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTimelineEventDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTimelineEventDestroyInput build() {
        return new GitLabTimelineEventDestroyInput(clientMutationId, id);
    }
}
