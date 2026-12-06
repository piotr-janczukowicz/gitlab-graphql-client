package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateAlertIssueInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;

    private GitLabCreateAlertIssueInputBuilder() {}

    public static GitLabCreateAlertIssueInputBuilder builder() {
        return new GitLabCreateAlertIssueInputBuilder();
    }

    public static GitLabCreateAlertIssueInputBuilder builder(final GitLabCreateAlertIssueInput from) {
        return new GitLabCreateAlertIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid());
    }

    public GitLabCreateAlertIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateAlertIssueInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateAlertIssueInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCreateAlertIssueInput build() {
        return new GitLabCreateAlertIssueInput(clientMutationId, projectPath, iid);
    }
}
