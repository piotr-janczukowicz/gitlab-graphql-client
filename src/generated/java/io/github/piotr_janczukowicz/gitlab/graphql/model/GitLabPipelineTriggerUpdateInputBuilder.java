package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineTriggerUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String description;

    private GitLabPipelineTriggerUpdateInputBuilder() {}

    public static GitLabPipelineTriggerUpdateInputBuilder builder() {
        return new GitLabPipelineTriggerUpdateInputBuilder();
    }

    public static GitLabPipelineTriggerUpdateInputBuilder builder(final GitLabPipelineTriggerUpdateInput from) {
        return new GitLabPipelineTriggerUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .description(from.description());
    }

    public GitLabPipelineTriggerUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineTriggerUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPipelineTriggerUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPipelineTriggerUpdateInput build() {
        return new GitLabPipelineTriggerUpdateInput(clientMutationId, id, description);
    }
}
