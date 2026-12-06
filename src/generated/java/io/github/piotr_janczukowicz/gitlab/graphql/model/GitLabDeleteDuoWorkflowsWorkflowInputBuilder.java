package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteDuoWorkflowsWorkflowInputBuilder {

    private String clientMutationId;
    private String workflowId;

    private GitLabDeleteDuoWorkflowsWorkflowInputBuilder() {}

    public static GitLabDeleteDuoWorkflowsWorkflowInputBuilder builder() {
        return new GitLabDeleteDuoWorkflowsWorkflowInputBuilder();
    }

    public static GitLabDeleteDuoWorkflowsWorkflowInputBuilder builder(final GitLabDeleteDuoWorkflowsWorkflowInput from) {
        return new GitLabDeleteDuoWorkflowsWorkflowInputBuilder()
                .clientMutationId(from.clientMutationId())
                .workflowId(from.workflowId());
    }

    public GitLabDeleteDuoWorkflowsWorkflowInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteDuoWorkflowsWorkflowInputBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabDeleteDuoWorkflowsWorkflowInput build() {
        return new GitLabDeleteDuoWorkflowsWorkflowInput(clientMutationId, workflowId);
    }
}
