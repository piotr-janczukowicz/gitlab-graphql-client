package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRunnerAssignToProjectInputBuilder {

    private String clientMutationId;
    private String runnerId;
    private String projectPath;

    private GitLabRunnerAssignToProjectInputBuilder() {}

    public static GitLabRunnerAssignToProjectInputBuilder builder() {
        return new GitLabRunnerAssignToProjectInputBuilder();
    }

    public static GitLabRunnerAssignToProjectInputBuilder builder(final GitLabRunnerAssignToProjectInput from) {
        return new GitLabRunnerAssignToProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .runnerId(from.runnerId())
                .projectPath(from.projectPath());
    }

    public GitLabRunnerAssignToProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnerAssignToProjectInputBuilder runnerId(final String runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitLabRunnerAssignToProjectInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabRunnerAssignToProjectInput build() {
        return new GitLabRunnerAssignToProjectInput(clientMutationId, runnerId, projectPath);
    }
}
