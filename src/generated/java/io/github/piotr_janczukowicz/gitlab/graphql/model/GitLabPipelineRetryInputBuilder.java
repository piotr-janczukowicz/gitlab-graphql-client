package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineRetryInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPipelineRetryInputBuilder() {}

    public static GitLabPipelineRetryInputBuilder builder() {
        return new GitLabPipelineRetryInputBuilder();
    }

    public static GitLabPipelineRetryInputBuilder builder(final GitLabPipelineRetryInput from) {
        return new GitLabPipelineRetryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPipelineRetryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineRetryInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineRetryInput build() {
        return new GitLabPipelineRetryInput(clientMutationId, id);
    }
}
