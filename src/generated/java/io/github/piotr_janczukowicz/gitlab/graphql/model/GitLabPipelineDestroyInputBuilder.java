package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPipelineDestroyInputBuilder() {}

    public static GitLabPipelineDestroyInputBuilder builder() {
        return new GitLabPipelineDestroyInputBuilder();
    }

    public static GitLabPipelineDestroyInputBuilder builder(final GitLabPipelineDestroyInput from) {
        return new GitLabPipelineDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPipelineDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineDestroyInput build() {
        return new GitLabPipelineDestroyInput(clientMutationId, id);
    }
}
