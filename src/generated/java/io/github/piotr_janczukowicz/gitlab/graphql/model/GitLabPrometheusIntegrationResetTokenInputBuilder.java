package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPrometheusIntegrationResetTokenInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabPrometheusIntegrationResetTokenInputBuilder() {}

    public static GitLabPrometheusIntegrationResetTokenInputBuilder builder() {
        return new GitLabPrometheusIntegrationResetTokenInputBuilder();
    }

    public static GitLabPrometheusIntegrationResetTokenInputBuilder builder(final GitLabPrometheusIntegrationResetTokenInput from) {
        return new GitLabPrometheusIntegrationResetTokenInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabPrometheusIntegrationResetTokenInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPrometheusIntegrationResetTokenInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPrometheusIntegrationResetTokenInput build() {
        return new GitLabPrometheusIntegrationResetTokenInput(clientMutationId, id);
    }
}
