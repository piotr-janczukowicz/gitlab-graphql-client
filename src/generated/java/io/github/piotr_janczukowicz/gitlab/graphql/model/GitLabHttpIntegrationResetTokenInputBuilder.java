package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabHttpIntegrationResetTokenInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabHttpIntegrationResetTokenInputBuilder() {}

    public static GitLabHttpIntegrationResetTokenInputBuilder builder() {
        return new GitLabHttpIntegrationResetTokenInputBuilder();
    }

    public static GitLabHttpIntegrationResetTokenInputBuilder builder(final GitLabHttpIntegrationResetTokenInput from) {
        return new GitLabHttpIntegrationResetTokenInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabHttpIntegrationResetTokenInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabHttpIntegrationResetTokenInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabHttpIntegrationResetTokenInput build() {
        return new GitLabHttpIntegrationResetTokenInput(clientMutationId, id);
    }
}
