package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabJobRetryInputBuilder {

    private String clientMutationId;
    private String id;
    private List<GitLabCiVariableInput> variables;
    private List<GitLabCiInputsInput> inputs;

    private GitLabJobRetryInputBuilder() {}

    public static GitLabJobRetryInputBuilder builder() {
        return new GitLabJobRetryInputBuilder();
    }

    public static GitLabJobRetryInputBuilder builder(final GitLabJobRetryInput from) {
        return new GitLabJobRetryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .variables(from.variables())
                .inputs(from.inputs());
    }

    public GitLabJobRetryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabJobRetryInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabJobRetryInputBuilder variables(final List<GitLabCiVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabJobRetryInputBuilder inputs(final List<GitLabCiInputsInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabJobRetryInput build() {
        return new GitLabJobRetryInput(clientMutationId, id, variables, inputs);
    }
}
