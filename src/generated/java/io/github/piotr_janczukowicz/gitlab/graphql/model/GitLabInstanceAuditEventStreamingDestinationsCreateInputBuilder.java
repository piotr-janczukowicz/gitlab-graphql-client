package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder {

    private String clientMutationId;
    private GitLabJson config;
    private String name;
    private String category;
    private String secretToken;

    private GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder() {}

    public static GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder builder() {
        return new GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder();
    }

    public static GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder builder(final GitLabInstanceAuditEventStreamingDestinationsCreateInput from) {
        return new GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .config(from.config())
                .name(from.name())
                .category(from.category())
                .secretToken(from.secretToken());
    }

    public GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder config(final GitLabJson config) {
        this.config = config;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsCreateInput build() {
        return new GitLabInstanceAuditEventStreamingDestinationsCreateInput(clientMutationId, config, name, category, secretToken);
    }
}
