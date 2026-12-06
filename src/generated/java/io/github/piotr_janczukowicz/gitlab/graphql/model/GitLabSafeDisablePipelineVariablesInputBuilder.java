package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSafeDisablePipelineVariablesInputBuilder {

    private String clientMutationId;
    private String fullPath;

    private GitLabSafeDisablePipelineVariablesInputBuilder() {}

    public static GitLabSafeDisablePipelineVariablesInputBuilder builder() {
        return new GitLabSafeDisablePipelineVariablesInputBuilder();
    }

    public static GitLabSafeDisablePipelineVariablesInputBuilder builder(final GitLabSafeDisablePipelineVariablesInput from) {
        return new GitLabSafeDisablePipelineVariablesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath());
    }

    public GitLabSafeDisablePipelineVariablesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSafeDisablePipelineVariablesInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabSafeDisablePipelineVariablesInput build() {
        return new GitLabSafeDisablePipelineVariablesInput(clientMutationId, fullPath);
    }
}
