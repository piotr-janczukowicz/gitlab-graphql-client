package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecretsManagerDeprovisionInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabProjectSecretsManagerDeprovisionInputBuilder() {}

    public static GitLabProjectSecretsManagerDeprovisionInputBuilder builder() {
        return new GitLabProjectSecretsManagerDeprovisionInputBuilder();
    }

    public static GitLabProjectSecretsManagerDeprovisionInputBuilder builder(final GitLabProjectSecretsManagerDeprovisionInput from) {
        return new GitLabProjectSecretsManagerDeprovisionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabProjectSecretsManagerDeprovisionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecretsManagerDeprovisionInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSecretsManagerDeprovisionInput build() {
        return new GitLabProjectSecretsManagerDeprovisionInput(clientMutationId, projectPath);
    }
}
