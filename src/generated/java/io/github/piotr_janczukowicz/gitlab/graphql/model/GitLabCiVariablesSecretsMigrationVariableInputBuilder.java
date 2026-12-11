package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiVariablesSecretsMigrationVariableInputBuilder {

    private String variableId;
    private String secretName;
    private String branch;

    private GitLabCiVariablesSecretsMigrationVariableInputBuilder() {}

    public static GitLabCiVariablesSecretsMigrationVariableInputBuilder builder() {
        return new GitLabCiVariablesSecretsMigrationVariableInputBuilder();
    }

    public static GitLabCiVariablesSecretsMigrationVariableInputBuilder builder(final GitLabCiVariablesSecretsMigrationVariableInput from) {
        return new GitLabCiVariablesSecretsMigrationVariableInputBuilder()
                .variableId(from.variableId())
                .secretName(from.secretName())
                .branch(from.branch());
    }

    public GitLabCiVariablesSecretsMigrationVariableInputBuilder variableId(final String variableId) {
        this.variableId = variableId;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationVariableInputBuilder secretName(final String secretName) {
        this.secretName = secretName;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationVariableInputBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationVariableInput build() {
        return new GitLabCiVariablesSecretsMigrationVariableInput(variableId, secretName, branch);
    }
}
