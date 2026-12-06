package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineScheduleTakeOwnershipInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPipelineScheduleTakeOwnershipInputBuilder() {}

    public static GitLabPipelineScheduleTakeOwnershipInputBuilder builder() {
        return new GitLabPipelineScheduleTakeOwnershipInputBuilder();
    }

    public static GitLabPipelineScheduleTakeOwnershipInputBuilder builder(final GitLabPipelineScheduleTakeOwnershipInput from) {
        return new GitLabPipelineScheduleTakeOwnershipInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPipelineScheduleTakeOwnershipInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineScheduleTakeOwnershipInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineScheduleTakeOwnershipInput build() {
        return new GitLabPipelineScheduleTakeOwnershipInput(clientMutationId, id);
    }
}
