package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSecretsManagerInitializeInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabGroupSecretsManagerInitializeInputBuilder() {}

    public static GitLabGroupSecretsManagerInitializeInputBuilder builder() {
        return new GitLabGroupSecretsManagerInitializeInputBuilder();
    }

    public static GitLabGroupSecretsManagerInitializeInputBuilder builder(final GitLabGroupSecretsManagerInitializeInput from) {
        return new GitLabGroupSecretsManagerInitializeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabGroupSecretsManagerInitializeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSecretsManagerInitializeInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGroupSecretsManagerInitializeInput build() {
        return new GitLabGroupSecretsManagerInitializeInput(clientMutationId, groupPath);
    }
}
