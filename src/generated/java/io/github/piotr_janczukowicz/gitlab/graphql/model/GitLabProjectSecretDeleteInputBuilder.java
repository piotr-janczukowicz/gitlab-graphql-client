package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecretDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;

    private GitLabProjectSecretDeleteInputBuilder() {}

    public static GitLabProjectSecretDeleteInputBuilder builder() {
        return new GitLabProjectSecretDeleteInputBuilder();
    }

    public static GitLabProjectSecretDeleteInputBuilder builder(final GitLabProjectSecretDeleteInput from) {
        return new GitLabProjectSecretDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name());
    }

    public GitLabProjectSecretDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecretDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSecretDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectSecretDeleteInput build() {
        return new GitLabProjectSecretDeleteInput(clientMutationId, projectPath, name);
    }
}
