package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemEnableAiPlanningInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemEnableAiPlanningInputBuilder() {}

    public static GitLabWorkItemEnableAiPlanningInputBuilder builder() {
        return new GitLabWorkItemEnableAiPlanningInputBuilder();
    }

    public static GitLabWorkItemEnableAiPlanningInputBuilder builder(final GitLabWorkItemEnableAiPlanningInput from) {
        return new GitLabWorkItemEnableAiPlanningInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemEnableAiPlanningInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemEnableAiPlanningInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemEnableAiPlanningInput build() {
        return new GitLabWorkItemEnableAiPlanningInput(clientMutationId, id);
    }
}
