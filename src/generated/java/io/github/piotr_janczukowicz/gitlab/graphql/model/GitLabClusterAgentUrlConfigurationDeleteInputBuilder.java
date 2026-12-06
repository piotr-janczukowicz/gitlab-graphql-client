package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabClusterAgentUrlConfigurationDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabClusterAgentUrlConfigurationDeleteInputBuilder() {}

    public static GitLabClusterAgentUrlConfigurationDeleteInputBuilder builder() {
        return new GitLabClusterAgentUrlConfigurationDeleteInputBuilder();
    }

    public static GitLabClusterAgentUrlConfigurationDeleteInputBuilder builder(final GitLabClusterAgentUrlConfigurationDeleteInput from) {
        return new GitLabClusterAgentUrlConfigurationDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabClusterAgentUrlConfigurationDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationDeleteInput build() {
        return new GitLabClusterAgentUrlConfigurationDeleteInput(clientMutationId, id);
    }
}
