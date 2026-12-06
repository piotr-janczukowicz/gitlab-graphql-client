package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabConfigureSastIacInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabConfigureSastIacInputBuilder() {}

    public static GitLabConfigureSastIacInputBuilder builder() {
        return new GitLabConfigureSastIacInputBuilder();
    }

    public static GitLabConfigureSastIacInputBuilder builder(final GitLabConfigureSastIacInput from) {
        return new GitLabConfigureSastIacInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabConfigureSastIacInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabConfigureSastIacInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabConfigureSastIacInput build() {
        return new GitLabConfigureSastIacInput(clientMutationId, projectPath);
    }
}
