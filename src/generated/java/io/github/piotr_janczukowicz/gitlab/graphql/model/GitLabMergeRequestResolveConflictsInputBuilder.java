package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestResolveConflictsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String commitMessage;
    private List<GitLabMergeRequestConflictFileResolutionInput> files;

    private GitLabMergeRequestResolveConflictsInputBuilder() {}

    public static GitLabMergeRequestResolveConflictsInputBuilder builder() {
        return new GitLabMergeRequestResolveConflictsInputBuilder();
    }

    public static GitLabMergeRequestResolveConflictsInputBuilder builder(final GitLabMergeRequestResolveConflictsInput from) {
        return new GitLabMergeRequestResolveConflictsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .commitMessage(from.commitMessage())
                .files(from.files());
    }

    public GitLabMergeRequestResolveConflictsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestResolveConflictsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestResolveConflictsInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestResolveConflictsInputBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabMergeRequestResolveConflictsInputBuilder files(final List<GitLabMergeRequestConflictFileResolutionInput> files) {
        this.files = files;
        return this;
    }

    public GitLabMergeRequestResolveConflictsInput build() {
        return new GitLabMergeRequestResolveConflictsInput(clientMutationId, projectPath, iid, commitMessage, files);
    }
}
