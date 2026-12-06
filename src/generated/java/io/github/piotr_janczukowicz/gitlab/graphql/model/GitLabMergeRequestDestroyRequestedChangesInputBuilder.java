package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestDestroyRequestedChangesInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;

    private GitLabMergeRequestDestroyRequestedChangesInputBuilder() {}

    public static GitLabMergeRequestDestroyRequestedChangesInputBuilder builder() {
        return new GitLabMergeRequestDestroyRequestedChangesInputBuilder();
    }

    public static GitLabMergeRequestDestroyRequestedChangesInputBuilder builder(final GitLabMergeRequestDestroyRequestedChangesInput from) {
        return new GitLabMergeRequestDestroyRequestedChangesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid());
    }

    public GitLabMergeRequestDestroyRequestedChangesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestDestroyRequestedChangesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestDestroyRequestedChangesInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestDestroyRequestedChangesInput build() {
        return new GitLabMergeRequestDestroyRequestedChangesInput(clientMutationId, projectPath, iid);
    }
}
