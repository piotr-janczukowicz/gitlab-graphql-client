package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssuableResourceLinkDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabIssuableResourceLinkDestroyInputBuilder() {}

    public static GitLabIssuableResourceLinkDestroyInputBuilder builder() {
        return new GitLabIssuableResourceLinkDestroyInputBuilder();
    }

    public static GitLabIssuableResourceLinkDestroyInputBuilder builder(final GitLabIssuableResourceLinkDestroyInput from) {
        return new GitLabIssuableResourceLinkDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabIssuableResourceLinkDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssuableResourceLinkDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabIssuableResourceLinkDestroyInput build() {
        return new GitLabIssuableResourceLinkDestroyInput(clientMutationId, id);
    }
}
