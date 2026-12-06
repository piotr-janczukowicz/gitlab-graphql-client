package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiFlowScheduleDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabAiFlowScheduleDeleteInputBuilder() {}

    public static GitLabAiFlowScheduleDeleteInputBuilder builder() {
        return new GitLabAiFlowScheduleDeleteInputBuilder();
    }

    public static GitLabAiFlowScheduleDeleteInputBuilder builder(final GitLabAiFlowScheduleDeleteInput from) {
        return new GitLabAiFlowScheduleDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabAiFlowScheduleDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiFlowScheduleDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiFlowScheduleDeleteInput build() {
        return new GitLabAiFlowScheduleDeleteInput(clientMutationId, id);
    }
}
