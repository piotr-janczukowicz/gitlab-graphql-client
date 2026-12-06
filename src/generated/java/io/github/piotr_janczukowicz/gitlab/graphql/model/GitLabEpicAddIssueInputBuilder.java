package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicAddIssueInputBuilder {

    private String clientMutationId;
    private String iid;
    private String groupPath;
    private String projectPath;
    private String issueIid;

    private GitLabEpicAddIssueInputBuilder() {}

    public static GitLabEpicAddIssueInputBuilder builder() {
        return new GitLabEpicAddIssueInputBuilder();
    }

    public static GitLabEpicAddIssueInputBuilder builder(final GitLabEpicAddIssueInput from) {
        return new GitLabEpicAddIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .iid(from.iid())
                .groupPath(from.groupPath())
                .projectPath(from.projectPath())
                .issueIid(from.issueIid());
    }

    public GitLabEpicAddIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEpicAddIssueInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabEpicAddIssueInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabEpicAddIssueInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabEpicAddIssueInputBuilder issueIid(final String issueIid) {
        this.issueIid = issueIid;
        return this;
    }

    public GitLabEpicAddIssueInput build() {
        return new GitLabEpicAddIssueInput(clientMutationId, iid, groupPath, projectPath, issueIid);
    }
}
