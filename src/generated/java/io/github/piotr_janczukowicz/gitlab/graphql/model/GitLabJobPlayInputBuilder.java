package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabJobPlayInputBuilder {

    private String clientMutationId;
    private String id;
    private List<GitLabCiVariableInput> variables;
    private List<GitLabCiInputsInput> inputs;

    private GitLabJobPlayInputBuilder() {}

    public static GitLabJobPlayInputBuilder builder() {
        return new GitLabJobPlayInputBuilder();
    }

    public static GitLabJobPlayInputBuilder builder(final GitLabJobPlayInput from) {
        return new GitLabJobPlayInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .variables(from.variables())
                .inputs(from.inputs());
    }

    public GitLabJobPlayInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabJobPlayInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabJobPlayInputBuilder variables(final List<GitLabCiVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabJobPlayInputBuilder inputs(final List<GitLabCiInputsInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabJobPlayInput build() {
        return new GitLabJobPlayInput(clientMutationId, id, variables, inputs);
    }
}
