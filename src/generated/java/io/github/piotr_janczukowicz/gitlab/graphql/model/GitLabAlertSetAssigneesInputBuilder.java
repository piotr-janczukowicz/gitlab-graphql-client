package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAlertSetAssigneesInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> assigneeUsernames;
    private GitLabMutationOperationMode operationMode;

    private GitLabAlertSetAssigneesInputBuilder() {}

    public static GitLabAlertSetAssigneesInputBuilder builder() {
        return new GitLabAlertSetAssigneesInputBuilder();
    }

    public static GitLabAlertSetAssigneesInputBuilder builder(final GitLabAlertSetAssigneesInput from) {
        return new GitLabAlertSetAssigneesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .assigneeUsernames(from.assigneeUsernames())
                .operationMode(from.operationMode());
    }

    public GitLabAlertSetAssigneesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAlertSetAssigneesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAlertSetAssigneesInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabAlertSetAssigneesInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabAlertSetAssigneesInputBuilder operationMode(final GitLabMutationOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabAlertSetAssigneesInput build() {
        return new GitLabAlertSetAssigneesInput(clientMutationId, projectPath, iid, assigneeUsernames, operationMode);
    }
}
