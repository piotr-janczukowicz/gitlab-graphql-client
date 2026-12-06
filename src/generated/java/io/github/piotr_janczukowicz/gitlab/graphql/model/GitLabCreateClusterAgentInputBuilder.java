package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateClusterAgentInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;

    private GitLabCreateClusterAgentInputBuilder() {}

    public static GitLabCreateClusterAgentInputBuilder builder() {
        return new GitLabCreateClusterAgentInputBuilder();
    }

    public static GitLabCreateClusterAgentInputBuilder builder(final GitLabCreateClusterAgentInput from) {
        return new GitLabCreateClusterAgentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name());
    }

    public GitLabCreateClusterAgentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateClusterAgentInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateClusterAgentInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCreateClusterAgentInput build() {
        return new GitLabCreateClusterAgentInput(clientMutationId, projectPath, name);
    }
}
