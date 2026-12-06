package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteCustomDashboardInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDeleteCustomDashboardInputBuilder() {}

    public static GitLabDeleteCustomDashboardInputBuilder builder() {
        return new GitLabDeleteCustomDashboardInputBuilder();
    }

    public static GitLabDeleteCustomDashboardInputBuilder builder(final GitLabDeleteCustomDashboardInput from) {
        return new GitLabDeleteCustomDashboardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDeleteCustomDashboardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteCustomDashboardInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDeleteCustomDashboardInput build() {
        return new GitLabDeleteCustomDashboardInput(clientMutationId, id);
    }
}
