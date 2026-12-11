package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiVariablesSecretsMigrationStartInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private List<GitLabCiVariablesSecretsMigrationVariableInput> variables;
    private List<String> retryItemIds;

    private GitLabCiVariablesSecretsMigrationStartInputBuilder() {}

    public static GitLabCiVariablesSecretsMigrationStartInputBuilder builder() {
        return new GitLabCiVariablesSecretsMigrationStartInputBuilder();
    }

    public static GitLabCiVariablesSecretsMigrationStartInputBuilder builder(final GitLabCiVariablesSecretsMigrationStartInput from) {
        return new GitLabCiVariablesSecretsMigrationStartInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .variables(from.variables())
                .retryItemIds(from.retryItemIds());
    }

    public GitLabCiVariablesSecretsMigrationStartInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationStartInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationStartInputBuilder variables(final List<GitLabCiVariablesSecretsMigrationVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationStartInputBuilder retryItemIds(final List<String> retryItemIds) {
        this.retryItemIds = retryItemIds;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationStartInput build() {
        return new GitLabCiVariablesSecretsMigrationStartInput(clientMutationId, projectPath, variables, retryItemIds);
    }
}
