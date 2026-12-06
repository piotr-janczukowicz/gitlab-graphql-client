package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSecretDeleteInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String name;

    private GitLabGroupSecretDeleteInputBuilder() {}

    public static GitLabGroupSecretDeleteInputBuilder builder() {
        return new GitLabGroupSecretDeleteInputBuilder();
    }

    public static GitLabGroupSecretDeleteInputBuilder builder(final GitLabGroupSecretDeleteInput from) {
        return new GitLabGroupSecretDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .name(from.name());
    }

    public GitLabGroupSecretDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSecretDeleteInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGroupSecretDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupSecretDeleteInput build() {
        return new GitLabGroupSecretDeleteInput(clientMutationId, groupPath, name);
    }
}
