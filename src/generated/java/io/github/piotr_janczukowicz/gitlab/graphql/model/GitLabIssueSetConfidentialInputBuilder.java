package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueSetConfidentialInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private Boolean confidential;

    private GitLabIssueSetConfidentialInputBuilder() {}

    public static GitLabIssueSetConfidentialInputBuilder builder() {
        return new GitLabIssueSetConfidentialInputBuilder();
    }

    public static GitLabIssueSetConfidentialInputBuilder builder(final GitLabIssueSetConfidentialInput from) {
        return new GitLabIssueSetConfidentialInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .confidential(from.confidential());
    }

    public GitLabIssueSetConfidentialInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetConfidentialInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetConfidentialInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetConfidentialInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabIssueSetConfidentialInput build() {
        return new GitLabIssueSetConfidentialInput(clientMutationId, projectPath, iid, confidential);
    }
}
