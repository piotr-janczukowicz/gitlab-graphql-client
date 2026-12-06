package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineTriggerDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPipelineTriggerDeleteInputBuilder() {}

    public static GitLabPipelineTriggerDeleteInputBuilder builder() {
        return new GitLabPipelineTriggerDeleteInputBuilder();
    }

    public static GitLabPipelineTriggerDeleteInputBuilder builder(final GitLabPipelineTriggerDeleteInput from) {
        return new GitLabPipelineTriggerDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPipelineTriggerDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineTriggerDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineTriggerDeleteInput build() {
        return new GitLabPipelineTriggerDeleteInput(clientMutationId, id);
    }
}
