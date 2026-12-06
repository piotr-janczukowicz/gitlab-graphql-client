package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPipelineCreateInputBuilder {

    private String clientMutationId;
    private Boolean async;
    private String projectPath;
    private String ref;
    private List<GitLabCiVariableInput> variables;
    private List<GitLabCiInputsInput> inputs;
    private String mergeRequestIid;

    private GitLabPipelineCreateInputBuilder() {}

    public static GitLabPipelineCreateInputBuilder builder() {
        return new GitLabPipelineCreateInputBuilder();
    }

    public static GitLabPipelineCreateInputBuilder builder(final GitLabPipelineCreateInput from) {
        return new GitLabPipelineCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .async(from.async())
                .projectPath(from.projectPath())
                .ref(from.ref())
                .variables(from.variables())
                .inputs(from.inputs())
                .mergeRequestIid(from.mergeRequestIid());
    }

    public GitLabPipelineCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineCreateInputBuilder async(final Boolean async) {
        this.async = async;
        return this;
    }

    public GitLabPipelineCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabPipelineCreateInputBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabPipelineCreateInputBuilder variables(final List<GitLabCiVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabPipelineCreateInputBuilder inputs(final List<GitLabCiInputsInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabPipelineCreateInputBuilder mergeRequestIid(final String mergeRequestIid) {
        this.mergeRequestIid = mergeRequestIid;
        return this;
    }

    public GitLabPipelineCreateInput build() {
        return new GitLabPipelineCreateInput(clientMutationId, async, projectPath, ref, variables, inputs, mergeRequestIid);
    }
}
