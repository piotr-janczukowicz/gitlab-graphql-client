package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkspaceVariableInputBuilder {

    private String key;
    private GitLabWorkspaceVariableInputType type;
    private String value;
    private GitLabWorkspaceVariableType variableType;

    private GitLabWorkspaceVariableInputBuilder() {}

    public static GitLabWorkspaceVariableInputBuilder builder() {
        return new GitLabWorkspaceVariableInputBuilder();
    }

    public static GitLabWorkspaceVariableInputBuilder builder(final GitLabWorkspaceVariableInput from) {
        return new GitLabWorkspaceVariableInputBuilder()
                .key(from.key())
                .type(from.type())
                .value(from.value())
                .variableType(from.variableType());
    }

    public GitLabWorkspaceVariableInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabWorkspaceVariableInputBuilder type(final GitLabWorkspaceVariableInputType type) {
        this.type = type;
        return this;
    }

    public GitLabWorkspaceVariableInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabWorkspaceVariableInputBuilder variableType(final GitLabWorkspaceVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabWorkspaceVariableInput build() {
        return new GitLabWorkspaceVariableInput(key, type, value, variableType);
    }
}
