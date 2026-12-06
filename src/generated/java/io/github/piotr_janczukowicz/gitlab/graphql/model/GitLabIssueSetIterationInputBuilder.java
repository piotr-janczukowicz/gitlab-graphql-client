package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueSetIterationInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String iterationId;

    private GitLabIssueSetIterationInputBuilder() {}

    public static GitLabIssueSetIterationInputBuilder builder() {
        return new GitLabIssueSetIterationInputBuilder();
    }

    public static GitLabIssueSetIterationInputBuilder builder(final GitLabIssueSetIterationInput from) {
        return new GitLabIssueSetIterationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .iterationId(from.iterationId());
    }

    public GitLabIssueSetIterationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetIterationInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetIterationInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetIterationInputBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabIssueSetIterationInput build() {
        return new GitLabIssueSetIterationInput(clientMutationId, projectPath, iid, iterationId);
    }
}
