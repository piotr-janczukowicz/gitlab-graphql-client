package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAlertTodoCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;

    private GitLabAlertTodoCreateInputBuilder() {}

    public static GitLabAlertTodoCreateInputBuilder builder() {
        return new GitLabAlertTodoCreateInputBuilder();
    }

    public static GitLabAlertTodoCreateInputBuilder builder(final GitLabAlertTodoCreateInput from) {
        return new GitLabAlertTodoCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid());
    }

    public GitLabAlertTodoCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAlertTodoCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAlertTodoCreateInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabAlertTodoCreateInput build() {
        return new GitLabAlertTodoCreateInput(clientMutationId, projectPath, iid);
    }
}
