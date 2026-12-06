package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestRequestChangesInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;

    private GitLabMergeRequestRequestChangesInputBuilder() {}

    public static GitLabMergeRequestRequestChangesInputBuilder builder() {
        return new GitLabMergeRequestRequestChangesInputBuilder();
    }

    public static GitLabMergeRequestRequestChangesInputBuilder builder(final GitLabMergeRequestRequestChangesInput from) {
        return new GitLabMergeRequestRequestChangesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid());
    }

    public GitLabMergeRequestRequestChangesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestRequestChangesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestRequestChangesInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestRequestChangesInput build() {
        return new GitLabMergeRequestRequestChangesInput(clientMutationId, projectPath, iid);
    }
}
