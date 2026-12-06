package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabJiraImportStartInputBuilder {

    private String clientMutationId;
    private String jiraProjectKey;
    private String jiraProjectName;
    private String projectPath;
    private List<GitLabJiraUsersMappingInputType> usersMapping;

    private GitLabJiraImportStartInputBuilder() {}

    public static GitLabJiraImportStartInputBuilder builder() {
        return new GitLabJiraImportStartInputBuilder();
    }

    public static GitLabJiraImportStartInputBuilder builder(final GitLabJiraImportStartInput from) {
        return new GitLabJiraImportStartInputBuilder()
                .clientMutationId(from.clientMutationId())
                .jiraProjectKey(from.jiraProjectKey())
                .jiraProjectName(from.jiraProjectName())
                .projectPath(from.projectPath())
                .usersMapping(from.usersMapping());
    }

    public GitLabJiraImportStartInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabJiraImportStartInputBuilder jiraProjectKey(final String jiraProjectKey) {
        this.jiraProjectKey = jiraProjectKey;
        return this;
    }

    public GitLabJiraImportStartInputBuilder jiraProjectName(final String jiraProjectName) {
        this.jiraProjectName = jiraProjectName;
        return this;
    }

    public GitLabJiraImportStartInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabJiraImportStartInputBuilder usersMapping(final List<GitLabJiraUsersMappingInputType> usersMapping) {
        this.usersMapping = usersMapping;
        return this;
    }

    public GitLabJiraImportStartInput build() {
        return new GitLabJiraImportStartInput(clientMutationId, jiraProjectKey, jiraProjectName, projectPath, usersMapping);
    }
}
