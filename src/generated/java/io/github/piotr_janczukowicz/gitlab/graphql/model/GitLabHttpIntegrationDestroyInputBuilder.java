package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabHttpIntegrationDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabHttpIntegrationDestroyInputBuilder() {}

    public static GitLabHttpIntegrationDestroyInputBuilder builder() {
        return new GitLabHttpIntegrationDestroyInputBuilder();
    }

    public static GitLabHttpIntegrationDestroyInputBuilder builder(final GitLabHttpIntegrationDestroyInput from) {
        return new GitLabHttpIntegrationDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabHttpIntegrationDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabHttpIntegrationDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabHttpIntegrationDestroyInput build() {
        return new GitLabHttpIntegrationDestroyInput(clientMutationId, id);
    }
}
