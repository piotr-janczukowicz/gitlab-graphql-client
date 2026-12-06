package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAcceptInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private GitLabMergeStrategyEnum strategy;
    private String commitMessage;
    private String sha;
    private String squashCommitMessage;
    private Boolean shouldRemoveSourceBranch;
    private Boolean squash;

    private GitLabMergeRequestAcceptInputBuilder() {}

    public static GitLabMergeRequestAcceptInputBuilder builder() {
        return new GitLabMergeRequestAcceptInputBuilder();
    }

    public static GitLabMergeRequestAcceptInputBuilder builder(final GitLabMergeRequestAcceptInput from) {
        return new GitLabMergeRequestAcceptInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .strategy(from.strategy())
                .commitMessage(from.commitMessage())
                .sha(from.sha())
                .squashCommitMessage(from.squashCommitMessage())
                .shouldRemoveSourceBranch(from.shouldRemoveSourceBranch())
                .squash(from.squash());
    }

    public GitLabMergeRequestAcceptInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestAcceptInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestAcceptInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestAcceptInputBuilder strategy(final GitLabMergeStrategyEnum strategy) {
        this.strategy = strategy;
        return this;
    }

    public GitLabMergeRequestAcceptInputBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabMergeRequestAcceptInputBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabMergeRequestAcceptInputBuilder squashCommitMessage(final String squashCommitMessage) {
        this.squashCommitMessage = squashCommitMessage;
        return this;
    }

    public GitLabMergeRequestAcceptInputBuilder shouldRemoveSourceBranch(final Boolean shouldRemoveSourceBranch) {
        this.shouldRemoveSourceBranch = shouldRemoveSourceBranch;
        return this;
    }

    public GitLabMergeRequestAcceptInputBuilder squash(final Boolean squash) {
        this.squash = squash;
        return this;
    }

    public GitLabMergeRequestAcceptInput build() {
        return new GitLabMergeRequestAcceptInput(clientMutationId, projectPath, iid, strategy, commitMessage, sha, squashCommitMessage, shouldRemoveSourceBranch, squash);
    }
}
