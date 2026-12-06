package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCommitCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String branch;
    private String startBranch;
    private String startSha;
    private String startProjectPath;
    private String message;
    private List<GitLabCommitAction> actions;
    private Boolean allowEmpty;

    private GitLabCommitCreateInputBuilder() {}

    public static GitLabCommitCreateInputBuilder builder() {
        return new GitLabCommitCreateInputBuilder();
    }

    public static GitLabCommitCreateInputBuilder builder(final GitLabCommitCreateInput from) {
        return new GitLabCommitCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .branch(from.branch())
                .startBranch(from.startBranch())
                .startSha(from.startSha())
                .startProjectPath(from.startProjectPath())
                .message(from.message())
                .actions(from.actions())
                .allowEmpty(from.allowEmpty());
    }

    public GitLabCommitCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCommitCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCommitCreateInputBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabCommitCreateInputBuilder startBranch(final String startBranch) {
        this.startBranch = startBranch;
        return this;
    }

    public GitLabCommitCreateInputBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabCommitCreateInputBuilder startProjectPath(final String startProjectPath) {
        this.startProjectPath = startProjectPath;
        return this;
    }

    public GitLabCommitCreateInputBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabCommitCreateInputBuilder actions(final List<GitLabCommitAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitLabCommitCreateInputBuilder allowEmpty(final Boolean allowEmpty) {
        this.allowEmpty = allowEmpty;
        return this;
    }

    public GitLabCommitCreateInput build() {
        return new GitLabCommitCreateInput(clientMutationId, projectPath, branch, startBranch, startSha, startProjectPath, message, actions, allowEmpty);
    }
}
