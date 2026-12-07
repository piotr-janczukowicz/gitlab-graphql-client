package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestPipelineCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<GitLabCiVariableInput> variables;
    private List<GitLabCiInputsInput> inputs;

    private GitLabMergeRequestPipelineCreateInputBuilder() {}

    public static GitLabMergeRequestPipelineCreateInputBuilder builder() {
        return new GitLabMergeRequestPipelineCreateInputBuilder();
    }

    public static GitLabMergeRequestPipelineCreateInputBuilder builder(final GitLabMergeRequestPipelineCreateInput from) {
        return new GitLabMergeRequestPipelineCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .variables(from.variables())
                .inputs(from.inputs());
    }

    public GitLabMergeRequestPipelineCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestPipelineCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestPipelineCreateInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestPipelineCreateInputBuilder variables(final List<GitLabCiVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabMergeRequestPipelineCreateInputBuilder inputs(final List<GitLabCiInputsInput> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabMergeRequestPipelineCreateInput build() {
        return new GitLabMergeRequestPipelineCreateInput(clientMutationId, projectPath, iid, variables, inputs);
    }
}
