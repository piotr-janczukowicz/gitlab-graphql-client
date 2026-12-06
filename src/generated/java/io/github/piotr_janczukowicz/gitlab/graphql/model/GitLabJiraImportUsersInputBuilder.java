package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJiraImportUsersInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private Integer startAt;

    private GitLabJiraImportUsersInputBuilder() {}

    public static GitLabJiraImportUsersInputBuilder builder() {
        return new GitLabJiraImportUsersInputBuilder();
    }

    public static GitLabJiraImportUsersInputBuilder builder(final GitLabJiraImportUsersInput from) {
        return new GitLabJiraImportUsersInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .startAt(from.startAt());
    }

    public GitLabJiraImportUsersInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabJiraImportUsersInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabJiraImportUsersInputBuilder startAt(final Integer startAt) {
        this.startAt = startAt;
        return this;
    }

    public GitLabJiraImportUsersInput build() {
        return new GitLabJiraImportUsersInput(clientMutationId, projectPath, startAt);
    }
}
