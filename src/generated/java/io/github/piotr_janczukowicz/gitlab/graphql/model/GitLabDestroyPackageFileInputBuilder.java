package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyPackageFileInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyPackageFileInputBuilder() {}

    public static GitLabDestroyPackageFileInputBuilder builder() {
        return new GitLabDestroyPackageFileInputBuilder();
    }

    public static GitLabDestroyPackageFileInputBuilder builder(final GitLabDestroyPackageFileInput from) {
        return new GitLabDestroyPackageFileInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyPackageFileInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyPackageFileInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyPackageFileInput build() {
        return new GitLabDestroyPackageFileInput(clientMutationId, id);
    }
}
