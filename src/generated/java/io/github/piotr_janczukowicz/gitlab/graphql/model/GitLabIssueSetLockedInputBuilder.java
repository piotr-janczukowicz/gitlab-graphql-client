package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueSetLockedInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private Boolean locked;

    private GitLabIssueSetLockedInputBuilder() {}

    public static GitLabIssueSetLockedInputBuilder builder() {
        return new GitLabIssueSetLockedInputBuilder();
    }

    public static GitLabIssueSetLockedInputBuilder builder(final GitLabIssueSetLockedInput from) {
        return new GitLabIssueSetLockedInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .locked(from.locked());
    }

    public GitLabIssueSetLockedInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetLockedInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetLockedInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetLockedInputBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabIssueSetLockedInput build() {
        return new GitLabIssueSetLockedInput(clientMutationId, projectPath, iid, locked);
    }
}
