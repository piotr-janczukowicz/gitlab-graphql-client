package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateAlertStatusInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private GitLabAlertManagementStatus status;

    private GitLabUpdateAlertStatusInputBuilder() {}

    public static GitLabUpdateAlertStatusInputBuilder builder() {
        return new GitLabUpdateAlertStatusInputBuilder();
    }

    public static GitLabUpdateAlertStatusInputBuilder builder(final GitLabUpdateAlertStatusInput from) {
        return new GitLabUpdateAlertStatusInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .status(from.status());
    }

    public GitLabUpdateAlertStatusInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateAlertStatusInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUpdateAlertStatusInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabUpdateAlertStatusInputBuilder status(final GitLabAlertManagementStatus status) {
        this.status = status;
        return this;
    }

    public GitLabUpdateAlertStatusInput build() {
        return new GitLabUpdateAlertStatusInput(clientMutationId, projectPath, iid, status);
    }
}
