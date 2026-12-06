package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder() {}

    public static GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder builder() {
        return new GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder();
    }

    public static GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder builder(final GitLabInstanceAuditEventStreamingDestinationsDeleteInput from) {
        return new GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabInstanceAuditEventStreamingDestinationsDeleteInput build() {
        return new GitLabInstanceAuditEventStreamingDestinationsDeleteInput(clientMutationId, id);
    }
}
