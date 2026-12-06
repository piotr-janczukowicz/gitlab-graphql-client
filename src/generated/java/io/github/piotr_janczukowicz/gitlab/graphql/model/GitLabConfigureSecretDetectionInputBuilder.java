package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabConfigureSecretDetectionInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabConfigureSecretDetectionInputBuilder() {}

    public static GitLabConfigureSecretDetectionInputBuilder builder() {
        return new GitLabConfigureSecretDetectionInputBuilder();
    }

    public static GitLabConfigureSecretDetectionInputBuilder builder(final GitLabConfigureSecretDetectionInput from) {
        return new GitLabConfigureSecretDetectionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabConfigureSecretDetectionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabConfigureSecretDetectionInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabConfigureSecretDetectionInput build() {
        return new GitLabConfigureSecretDetectionInput(clientMutationId, projectPath);
    }
}
