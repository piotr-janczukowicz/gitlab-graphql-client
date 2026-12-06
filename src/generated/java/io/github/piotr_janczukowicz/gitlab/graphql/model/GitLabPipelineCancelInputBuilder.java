package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineCancelInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPipelineCancelInputBuilder() {}

    public static GitLabPipelineCancelInputBuilder builder() {
        return new GitLabPipelineCancelInputBuilder();
    }

    public static GitLabPipelineCancelInputBuilder builder(final GitLabPipelineCancelInput from) {
        return new GitLabPipelineCancelInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPipelineCancelInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineCancelInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineCancelInput build() {
        return new GitLabPipelineCancelInput(clientMutationId, id);
    }
}
