package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkspaceCreateInputBuilder {

    private String clientMutationId;
    private String clusterAgentId;
    private String desiredState;
    private String editor;
    private Integer maxHoursBeforeTermination;
    private String projectId;
    private String devfileRef;
    private String projectRef;
    private String devfilePath;
    private List<GitLabWorkspaceVariableInput> variables;
    private List<GitLabWorkspaceVariableInput> workspaceVariables;

    private GitLabWorkspaceCreateInputBuilder() {}

    public static GitLabWorkspaceCreateInputBuilder builder() {
        return new GitLabWorkspaceCreateInputBuilder();
    }

    public static GitLabWorkspaceCreateInputBuilder builder(final GitLabWorkspaceCreateInput from) {
        return new GitLabWorkspaceCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .clusterAgentId(from.clusterAgentId())
                .desiredState(from.desiredState())
                .editor(from.editor())
                .maxHoursBeforeTermination(from.maxHoursBeforeTermination())
                .projectId(from.projectId())
                .devfileRef(from.devfileRef())
                .projectRef(from.projectRef())
                .devfilePath(from.devfilePath())
                .variables(from.variables())
                .workspaceVariables(from.workspaceVariables());
    }

    public GitLabWorkspaceCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder desiredState(final String desiredState) {
        this.desiredState = desiredState;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder editor(final String editor) {
        this.editor = editor;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder maxHoursBeforeTermination(final Integer maxHoursBeforeTermination) {
        this.maxHoursBeforeTermination = maxHoursBeforeTermination;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder devfileRef(final String devfileRef) {
        this.devfileRef = devfileRef;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder projectRef(final String projectRef) {
        this.projectRef = projectRef;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder devfilePath(final String devfilePath) {
        this.devfilePath = devfilePath;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder variables(final List<GitLabWorkspaceVariableInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabWorkspaceCreateInputBuilder workspaceVariables(final List<GitLabWorkspaceVariableInput> workspaceVariables) {
        this.workspaceVariables = workspaceVariables;
        return this;
    }

    public GitLabWorkspaceCreateInput build() {
        return new GitLabWorkspaceCreateInput(clientMutationId, clusterAgentId, desiredState, editor, maxHoursBeforeTermination, projectId, devfileRef, projectRef, devfilePath, variables, workspaceVariables);
    }
}
