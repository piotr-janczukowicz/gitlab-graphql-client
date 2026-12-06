package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobTokenScopeRemoveGroupInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String targetGroupPath;

    private GitLabCiJobTokenScopeRemoveGroupInputBuilder() {}

    public static GitLabCiJobTokenScopeRemoveGroupInputBuilder builder() {
        return new GitLabCiJobTokenScopeRemoveGroupInputBuilder();
    }

    public static GitLabCiJobTokenScopeRemoveGroupInputBuilder builder(final GitLabCiJobTokenScopeRemoveGroupInput from) {
        return new GitLabCiJobTokenScopeRemoveGroupInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .targetGroupPath(from.targetGroupPath());
    }

    public GitLabCiJobTokenScopeRemoveGroupInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiJobTokenScopeRemoveGroupInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiJobTokenScopeRemoveGroupInputBuilder targetGroupPath(final String targetGroupPath) {
        this.targetGroupPath = targetGroupPath;
        return this;
    }

    public GitLabCiJobTokenScopeRemoveGroupInput build() {
        return new GitLabCiJobTokenScopeRemoveGroupInput(clientMutationId, projectPath, targetGroupPath);
    }
}
