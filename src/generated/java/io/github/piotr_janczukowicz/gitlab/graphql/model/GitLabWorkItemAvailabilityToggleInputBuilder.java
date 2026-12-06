package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemAvailabilityToggleInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String workItemTypeId;
    private GitLabWorkItemAvailabilityAction action;
    private GitLabWorkItemAvailabilityScope scope;

    private GitLabWorkItemAvailabilityToggleInputBuilder() {}

    public static GitLabWorkItemAvailabilityToggleInputBuilder builder() {
        return new GitLabWorkItemAvailabilityToggleInputBuilder();
    }

    public static GitLabWorkItemAvailabilityToggleInputBuilder builder(final GitLabWorkItemAvailabilityToggleInput from) {
        return new GitLabWorkItemAvailabilityToggleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .workItemTypeId(from.workItemTypeId())
                .action(from.action())
                .scope(from.scope());
    }

    public GitLabWorkItemAvailabilityToggleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemAvailabilityToggleInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabWorkItemAvailabilityToggleInputBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabWorkItemAvailabilityToggleInputBuilder action(final GitLabWorkItemAvailabilityAction action) {
        this.action = action;
        return this;
    }

    public GitLabWorkItemAvailabilityToggleInputBuilder scope(final GitLabWorkItemAvailabilityScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabWorkItemAvailabilityToggleInput build() {
        return new GitLabWorkItemAvailabilityToggleInput(clientMutationId, fullPath, workItemTypeId, action, scope);
    }
}
