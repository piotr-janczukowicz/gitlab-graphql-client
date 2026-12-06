package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder {

    private String clientMutationId;
    private String key;
    private String value;
    private String destinationId;
    private Boolean active;

    private GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder() {}

    public static GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder builder() {
        return new GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder();
    }

    public static GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder builder(final GitLabAuditEventsStreamingInstanceHeadersCreateInput from) {
        return new GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .key(from.key())
                .value(from.value())
                .destinationId(from.destinationId())
                .active(from.active());
    }

    public GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersCreateInput build() {
        return new GitLabAuditEventsStreamingInstanceHeadersCreateInput(clientMutationId, key, value, destinationId, active);
    }
}
