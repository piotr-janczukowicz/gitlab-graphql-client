package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder {

    private String clientMutationId;
    private GitLabJson config;
    private String name;
    private String category;
    private String groupPath;
    private String secretToken;

    private GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder() {}

    public static GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder builder() {
        return new GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder();
    }

    public static GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder builder(final GitLabGroupAuditEventStreamingDestinationsCreateInput from) {
        return new GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .config(from.config())
                .name(from.name())
                .category(from.category())
                .groupPath(from.groupPath())
                .secretToken(from.secretToken());
    }

    public GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder config(final GitLabJson config) {
        this.config = config;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsCreateInput build() {
        return new GitLabGroupAuditEventStreamingDestinationsCreateInput(clientMutationId, config, name, category, groupPath, secretToken);
    }
}
