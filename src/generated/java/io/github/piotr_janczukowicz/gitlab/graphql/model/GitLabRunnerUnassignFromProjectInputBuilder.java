package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRunnerUnassignFromProjectInputBuilder {

    private String clientMutationId;
    private String runnerId;
    private String projectPath;

    private GitLabRunnerUnassignFromProjectInputBuilder() {}

    public static GitLabRunnerUnassignFromProjectInputBuilder builder() {
        return new GitLabRunnerUnassignFromProjectInputBuilder();
    }

    public static GitLabRunnerUnassignFromProjectInputBuilder builder(final GitLabRunnerUnassignFromProjectInput from) {
        return new GitLabRunnerUnassignFromProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .runnerId(from.runnerId())
                .projectPath(from.projectPath());
    }

    public GitLabRunnerUnassignFromProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnerUnassignFromProjectInputBuilder runnerId(final String runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitLabRunnerUnassignFromProjectInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabRunnerUnassignFromProjectInput build() {
        return new GitLabRunnerUnassignFromProjectInput(clientMutationId, runnerId, projectPath);
    }
}
