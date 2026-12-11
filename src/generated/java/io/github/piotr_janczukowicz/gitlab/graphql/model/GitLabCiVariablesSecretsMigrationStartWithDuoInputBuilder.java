package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private List<GitLabCiVariablesSecretsMigrationVariableInput> variables;
    private List<String> retryItemIds;

    private GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder() {}

    public static GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder builder() {
        return new GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder();
    }

    public static GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder builder(final GitLabCiVariablesSecretsMigrationStartWithDuoInput from) {
        return new GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .variables(from.variables())
                .retryItemIds(from.retryItemIds());
    }

    public GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder variables(final List<GitLabCiVariablesSecretsMigrationVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder retryItemIds(final List<String> retryItemIds) {
        this.retryItemIds = retryItemIds;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationStartWithDuoInput build() {
        return new GitLabCiVariablesSecretsMigrationStartWithDuoInput(clientMutationId, projectPath, variables, retryItemIds);
    }
}
