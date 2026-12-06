package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabJson config;
    private String name;
    private String category;
    private String secretToken;
    private Boolean active;

    private GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder() {}

    public static GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder builder() {
        return new GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder();
    }

    public static GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder builder(final GitLabInstanceAuditEventStreamingDestinationsUpdateInput from) {
        return new GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .config(from.config())
                .name(from.name())
                .category(from.category())
                .secretToken(from.secretToken())
                .active(from.active());
    }

    public GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder config(final GitLabJson config) {
        this.config = config;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsUpdateInput build() {
        return new GitLabInstanceAuditEventStreamingDestinationsUpdateInput(clientMutationId, id, config, name, category, secretToken, active);
    }
}
