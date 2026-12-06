package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestSetAssigneesInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> assigneeUsernames;
    private GitLabMutationOperationMode operationMode;

    private GitLabMergeRequestSetAssigneesInputBuilder() {}

    public static GitLabMergeRequestSetAssigneesInputBuilder builder() {
        return new GitLabMergeRequestSetAssigneesInputBuilder();
    }

    public static GitLabMergeRequestSetAssigneesInputBuilder builder(final GitLabMergeRequestSetAssigneesInput from) {
        return new GitLabMergeRequestSetAssigneesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .assigneeUsernames(from.assigneeUsernames())
                .operationMode(from.operationMode());
    }

    public GitLabMergeRequestSetAssigneesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSetAssigneesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestSetAssigneesInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSetAssigneesInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabMergeRequestSetAssigneesInputBuilder operationMode(final GitLabMutationOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabMergeRequestSetAssigneesInput build() {
        return new GitLabMergeRequestSetAssigneesInput(clientMutationId, projectPath, iid, assigneeUsernames, operationMode);
    }
}
