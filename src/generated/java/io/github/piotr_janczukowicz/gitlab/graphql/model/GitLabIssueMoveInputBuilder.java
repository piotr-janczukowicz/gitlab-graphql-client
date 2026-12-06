package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueMoveInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String targetProjectPath;
    private String targetWorkItemTypeId;

    private GitLabIssueMoveInputBuilder() {}

    public static GitLabIssueMoveInputBuilder builder() {
        return new GitLabIssueMoveInputBuilder();
    }

    public static GitLabIssueMoveInputBuilder builder(final GitLabIssueMoveInput from) {
        return new GitLabIssueMoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .targetProjectPath(from.targetProjectPath())
                .targetWorkItemTypeId(from.targetWorkItemTypeId());
    }

    public GitLabIssueMoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueMoveInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueMoveInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueMoveInputBuilder targetProjectPath(final String targetProjectPath) {
        this.targetProjectPath = targetProjectPath;
        return this;
    }

    public GitLabIssueMoveInputBuilder targetWorkItemTypeId(final String targetWorkItemTypeId) {
        this.targetWorkItemTypeId = targetWorkItemTypeId;
        return this;
    }

    public GitLabIssueMoveInput build() {
        return new GitLabIssueMoveInput(clientMutationId, projectPath, iid, targetProjectPath, targetWorkItemTypeId);
    }
}
