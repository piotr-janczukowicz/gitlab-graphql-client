package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerVirtualRegistryCacheDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabContainerVirtualRegistryCacheDeleteInputBuilder() {}

    public static GitLabContainerVirtualRegistryCacheDeleteInputBuilder builder() {
        return new GitLabContainerVirtualRegistryCacheDeleteInputBuilder();
    }

    public static GitLabContainerVirtualRegistryCacheDeleteInputBuilder builder(final GitLabContainerVirtualRegistryCacheDeleteInput from) {
        return new GitLabContainerVirtualRegistryCacheDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabContainerVirtualRegistryCacheDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerVirtualRegistryCacheDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerVirtualRegistryCacheDeleteInput build() {
        return new GitLabContainerVirtualRegistryCacheDeleteInput(clientMutationId, id);
    }
}
