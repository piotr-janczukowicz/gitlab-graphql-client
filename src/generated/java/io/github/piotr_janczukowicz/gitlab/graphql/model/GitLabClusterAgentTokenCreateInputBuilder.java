package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabClusterAgentTokenCreateInputBuilder {

    private String clientMutationId;
    private String clusterAgentId;
    private String description;
    private String name;

    private GitLabClusterAgentTokenCreateInputBuilder() {}

    public static GitLabClusterAgentTokenCreateInputBuilder builder() {
        return new GitLabClusterAgentTokenCreateInputBuilder();
    }

    public static GitLabClusterAgentTokenCreateInputBuilder builder(final GitLabClusterAgentTokenCreateInput from) {
        return new GitLabClusterAgentTokenCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .clusterAgentId(from.clusterAgentId())
                .description(from.description())
                .name(from.name());
    }

    public GitLabClusterAgentTokenCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabClusterAgentTokenCreateInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabClusterAgentTokenCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabClusterAgentTokenCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClusterAgentTokenCreateInput build() {
        return new GitLabClusterAgentTokenCreateInput(clientMutationId, clusterAgentId, description, name);
    }
}
