package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSecretsManagerDeprovisionInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabGroupSecretsManagerDeprovisionInputBuilder() {}

    public static GitLabGroupSecretsManagerDeprovisionInputBuilder builder() {
        return new GitLabGroupSecretsManagerDeprovisionInputBuilder();
    }

    public static GitLabGroupSecretsManagerDeprovisionInputBuilder builder(final GitLabGroupSecretsManagerDeprovisionInput from) {
        return new GitLabGroupSecretsManagerDeprovisionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabGroupSecretsManagerDeprovisionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSecretsManagerDeprovisionInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGroupSecretsManagerDeprovisionInput build() {
        return new GitLabGroupSecretsManagerDeprovisionInput(clientMutationId, groupPath);
    }
}
