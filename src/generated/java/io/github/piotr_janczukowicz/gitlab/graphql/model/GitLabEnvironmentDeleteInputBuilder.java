package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEnvironmentDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabEnvironmentDeleteInputBuilder() {}

    public static GitLabEnvironmentDeleteInputBuilder builder() {
        return new GitLabEnvironmentDeleteInputBuilder();
    }

    public static GitLabEnvironmentDeleteInputBuilder builder(final GitLabEnvironmentDeleteInput from) {
        return new GitLabEnvironmentDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabEnvironmentDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEnvironmentDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEnvironmentDeleteInput build() {
        return new GitLabEnvironmentDeleteInput(clientMutationId, id);
    }
}
