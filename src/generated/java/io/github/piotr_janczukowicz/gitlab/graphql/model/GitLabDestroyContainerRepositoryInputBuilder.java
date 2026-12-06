package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyContainerRepositoryInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyContainerRepositoryInputBuilder() {}

    public static GitLabDestroyContainerRepositoryInputBuilder builder() {
        return new GitLabDestroyContainerRepositoryInputBuilder();
    }

    public static GitLabDestroyContainerRepositoryInputBuilder builder(final GitLabDestroyContainerRepositoryInput from) {
        return new GitLabDestroyContainerRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyContainerRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyContainerRepositoryInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyContainerRepositoryInput build() {
        return new GitLabDestroyContainerRepositoryInput(clientMutationId, id);
    }
}
