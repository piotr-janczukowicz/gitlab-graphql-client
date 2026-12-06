package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiVariableInputBuilder {

    private String key;
    private String value;
    private GitLabCiVariableType variableType;

    private GitLabCiVariableInputBuilder() {}

    public static GitLabCiVariableInputBuilder builder() {
        return new GitLabCiVariableInputBuilder();
    }

    public static GitLabCiVariableInputBuilder builder(final GitLabCiVariableInput from) {
        return new GitLabCiVariableInputBuilder()
                .key(from.key())
                .value(from.value())
                .variableType(from.variableType());
    }

    public GitLabCiVariableInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabCiVariableInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabCiVariableInputBuilder variableType(final GitLabCiVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabCiVariableInput build() {
        return new GitLabCiVariableInput(key, value, variableType);
    }
}
