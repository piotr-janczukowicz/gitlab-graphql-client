package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateDuoWorkflowWebSearchInputBuilder {

    private String clientMutationId;
    private String workflowId;
    private Boolean webSearchEnabled;

    private GitLabUpdateDuoWorkflowWebSearchInputBuilder() {}

    public static GitLabUpdateDuoWorkflowWebSearchInputBuilder builder() {
        return new GitLabUpdateDuoWorkflowWebSearchInputBuilder();
    }

    public static GitLabUpdateDuoWorkflowWebSearchInputBuilder builder(final GitLabUpdateDuoWorkflowWebSearchInput from) {
        return new GitLabUpdateDuoWorkflowWebSearchInputBuilder()
                .clientMutationId(from.clientMutationId())
                .workflowId(from.workflowId())
                .webSearchEnabled(from.webSearchEnabled());
    }

    public GitLabUpdateDuoWorkflowWebSearchInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateDuoWorkflowWebSearchInputBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabUpdateDuoWorkflowWebSearchInputBuilder webSearchEnabled(final Boolean webSearchEnabled) {
        this.webSearchEnabled = webSearchEnabled;
        return this;
    }

    public GitLabUpdateDuoWorkflowWebSearchInput build() {
        return new GitLabUpdateDuoWorkflowWebSearchInput(clientMutationId, workflowId, webSearchEnabled);
    }
}
