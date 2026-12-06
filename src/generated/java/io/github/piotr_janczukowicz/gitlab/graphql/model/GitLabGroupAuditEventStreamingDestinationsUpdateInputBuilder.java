package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabJson config;
    private String name;
    private String category;
    private String secretToken;
    private Boolean active;

    private GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder() {}

    public static GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder builder() {
        return new GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder();
    }

    public static GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder builder(final GitLabGroupAuditEventStreamingDestinationsUpdateInput from) {
        return new GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .config(from.config())
                .name(from.name())
                .category(from.category())
                .secretToken(from.secretToken())
                .active(from.active());
    }

    public GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder config(final GitLabJson config) {
        this.config = config;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsUpdateInput build() {
        return new GitLabGroupAuditEventStreamingDestinationsUpdateInput(clientMutationId, id, config, name, category, secretToken, active);
    }
}
