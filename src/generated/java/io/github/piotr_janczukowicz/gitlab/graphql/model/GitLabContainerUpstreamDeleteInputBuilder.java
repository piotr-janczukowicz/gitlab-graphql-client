package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerUpstreamDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabContainerUpstreamDeleteInputBuilder() {}

    public static GitLabContainerUpstreamDeleteInputBuilder builder() {
        return new GitLabContainerUpstreamDeleteInputBuilder();
    }

    public static GitLabContainerUpstreamDeleteInputBuilder builder(final GitLabContainerUpstreamDeleteInput from) {
        return new GitLabContainerUpstreamDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabContainerUpstreamDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerUpstreamDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerUpstreamDeleteInput build() {
        return new GitLabContainerUpstreamDeleteInput(clientMutationId, id);
    }
}
