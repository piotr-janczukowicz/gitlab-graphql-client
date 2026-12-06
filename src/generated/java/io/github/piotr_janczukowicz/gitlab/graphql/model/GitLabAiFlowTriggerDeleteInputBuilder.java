package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiFlowTriggerDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabAiFlowTriggerDeleteInputBuilder() {}

    public static GitLabAiFlowTriggerDeleteInputBuilder builder() {
        return new GitLabAiFlowTriggerDeleteInputBuilder();
    }

    public static GitLabAiFlowTriggerDeleteInputBuilder builder(final GitLabAiFlowTriggerDeleteInput from) {
        return new GitLabAiFlowTriggerDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabAiFlowTriggerDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiFlowTriggerDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiFlowTriggerDeleteInput build() {
        return new GitLabAiFlowTriggerDeleteInput(clientMutationId, id);
    }
}
