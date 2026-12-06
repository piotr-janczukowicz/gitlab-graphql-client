package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder() {}

    public static GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder builder() {
        return new GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder();
    }

    public static GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder builder(final GitLabGroupAuditEventStreamingDestinationsDeleteInput from) {
        return new GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupAuditEventStreamingDestinationsDeleteInput build() {
        return new GitLabGroupAuditEventStreamingDestinationsDeleteInput(clientMutationId, id);
    }
}
