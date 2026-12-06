package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobTokenScopeRemoveProjectInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String targetProjectPath;
    private GitLabCiJobTokenScopeDirection direction;

    private GitLabCiJobTokenScopeRemoveProjectInputBuilder() {}

    public static GitLabCiJobTokenScopeRemoveProjectInputBuilder builder() {
        return new GitLabCiJobTokenScopeRemoveProjectInputBuilder();
    }

    public static GitLabCiJobTokenScopeRemoveProjectInputBuilder builder(final GitLabCiJobTokenScopeRemoveProjectInput from) {
        return new GitLabCiJobTokenScopeRemoveProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .targetProjectPath(from.targetProjectPath())
                .direction(from.direction());
    }

    public GitLabCiJobTokenScopeRemoveProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiJobTokenScopeRemoveProjectInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiJobTokenScopeRemoveProjectInputBuilder targetProjectPath(final String targetProjectPath) {
        this.targetProjectPath = targetProjectPath;
        return this;
    }

    public GitLabCiJobTokenScopeRemoveProjectInputBuilder direction(final GitLabCiJobTokenScopeDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitLabCiJobTokenScopeRemoveProjectInput build() {
        return new GitLabCiJobTokenScopeRemoveProjectInput(clientMutationId, projectPath, targetProjectPath, direction);
    }
}
