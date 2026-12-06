package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenVirtualRegistryCacheDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMavenVirtualRegistryCacheDeleteInputBuilder() {}

    public static GitLabMavenVirtualRegistryCacheDeleteInputBuilder builder() {
        return new GitLabMavenVirtualRegistryCacheDeleteInputBuilder();
    }

    public static GitLabMavenVirtualRegistryCacheDeleteInputBuilder builder(final GitLabMavenVirtualRegistryCacheDeleteInput from) {
        return new GitLabMavenVirtualRegistryCacheDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMavenVirtualRegistryCacheDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenVirtualRegistryCacheDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenVirtualRegistryCacheDeleteInput build() {
        return new GitLabMavenVirtualRegistryCacheDeleteInput(clientMutationId, id);
    }
}
