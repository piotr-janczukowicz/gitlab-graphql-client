package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobTokenScopeAddProjectInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String targetProjectPath;
    private GitLabCiJobTokenScopeDirection direction;

    private GitLabCiJobTokenScopeAddProjectInputBuilder() {}

    public static GitLabCiJobTokenScopeAddProjectInputBuilder builder() {
        return new GitLabCiJobTokenScopeAddProjectInputBuilder();
    }

    public static GitLabCiJobTokenScopeAddProjectInputBuilder builder(final GitLabCiJobTokenScopeAddProjectInput from) {
        return new GitLabCiJobTokenScopeAddProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .targetProjectPath(from.targetProjectPath())
                .direction(from.direction());
    }

    public GitLabCiJobTokenScopeAddProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiJobTokenScopeAddProjectInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiJobTokenScopeAddProjectInputBuilder targetProjectPath(final String targetProjectPath) {
        this.targetProjectPath = targetProjectPath;
        return this;
    }

    public GitLabCiJobTokenScopeAddProjectInputBuilder direction(final GitLabCiJobTokenScopeDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitLabCiJobTokenScopeAddProjectInput build() {
        return new GitLabCiJobTokenScopeAddProjectInput(clientMutationId, projectPath, targetProjectPath, direction);
    }
}
