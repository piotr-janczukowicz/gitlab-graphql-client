package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyPackageInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyPackageInputBuilder() {}

    public static GitLabDestroyPackageInputBuilder builder() {
        return new GitLabDestroyPackageInputBuilder();
    }

    public static GitLabDestroyPackageInputBuilder builder(final GitLabDestroyPackageInput from) {
        return new GitLabDestroyPackageInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyPackageInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyPackageInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyPackageInput build() {
        return new GitLabDestroyPackageInput(clientMutationId, id);
    }
}
