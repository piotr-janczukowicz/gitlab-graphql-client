package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecretsManagerEnableAddOnInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabSecretsManagerEnableAddOnInputBuilder() {}

    public static GitLabSecretsManagerEnableAddOnInputBuilder builder() {
        return new GitLabSecretsManagerEnableAddOnInputBuilder();
    }

    public static GitLabSecretsManagerEnableAddOnInputBuilder builder(final GitLabSecretsManagerEnableAddOnInput from) {
        return new GitLabSecretsManagerEnableAddOnInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabSecretsManagerEnableAddOnInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecretsManagerEnableAddOnInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabSecretsManagerEnableAddOnInput build() {
        return new GitLabSecretsManagerEnableAddOnInput(clientMutationId, groupPath);
    }
}
