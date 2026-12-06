package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEnvironmentStopInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean force;

    private GitLabEnvironmentStopInputBuilder() {}

    public static GitLabEnvironmentStopInputBuilder builder() {
        return new GitLabEnvironmentStopInputBuilder();
    }

    public static GitLabEnvironmentStopInputBuilder builder(final GitLabEnvironmentStopInput from) {
        return new GitLabEnvironmentStopInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .force(from.force());
    }

    public GitLabEnvironmentStopInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEnvironmentStopInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEnvironmentStopInputBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitLabEnvironmentStopInput build() {
        return new GitLabEnvironmentStopInput(clientMutationId, id, force);
    }
}
