package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSyncForkInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String targetBranch;

    private GitLabProjectSyncForkInputBuilder() {}

    public static GitLabProjectSyncForkInputBuilder builder() {
        return new GitLabProjectSyncForkInputBuilder();
    }

    public static GitLabProjectSyncForkInputBuilder builder(final GitLabProjectSyncForkInput from) {
        return new GitLabProjectSyncForkInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .targetBranch(from.targetBranch());
    }

    public GitLabProjectSyncForkInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSyncForkInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSyncForkInputBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectSyncForkInput build() {
        return new GitLabProjectSyncForkInput(clientMutationId, projectPath, targetBranch);
    }
}
