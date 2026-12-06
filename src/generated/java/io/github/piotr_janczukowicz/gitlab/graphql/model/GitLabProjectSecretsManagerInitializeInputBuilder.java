package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecretsManagerInitializeInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabProjectSecretsManagerInitializeInputBuilder() {}

    public static GitLabProjectSecretsManagerInitializeInputBuilder builder() {
        return new GitLabProjectSecretsManagerInitializeInputBuilder();
    }

    public static GitLabProjectSecretsManagerInitializeInputBuilder builder(final GitLabProjectSecretsManagerInitializeInput from) {
        return new GitLabProjectSecretsManagerInitializeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabProjectSecretsManagerInitializeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecretsManagerInitializeInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSecretsManagerInitializeInput build() {
        return new GitLabProjectSecretsManagerInitializeInput(clientMutationId, projectPath);
    }
}
