package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetPreReceiveSecretDetectionInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private Boolean enable;

    private GitLabSetPreReceiveSecretDetectionInputBuilder() {}

    public static GitLabSetPreReceiveSecretDetectionInputBuilder builder() {
        return new GitLabSetPreReceiveSecretDetectionInputBuilder();
    }

    public static GitLabSetPreReceiveSecretDetectionInputBuilder builder(final GitLabSetPreReceiveSecretDetectionInput from) {
        return new GitLabSetPreReceiveSecretDetectionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .enable(from.enable());
    }

    public GitLabSetPreReceiveSecretDetectionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetPreReceiveSecretDetectionInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSetPreReceiveSecretDetectionInputBuilder enable(final Boolean enable) {
        this.enable = enable;
        return this;
    }

    public GitLabSetPreReceiveSecretDetectionInput build() {
        return new GitLabSetPreReceiveSecretDetectionInput(clientMutationId, namespacePath, enable);
    }
}
