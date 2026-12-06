package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsStreamingHeadersCreateInputBuilder {

    private String clientMutationId;
    private String key;
    private String value;
    private String destinationId;
    private Boolean active;

    private GitLabAuditEventsStreamingHeadersCreateInputBuilder() {}

    public static GitLabAuditEventsStreamingHeadersCreateInputBuilder builder() {
        return new GitLabAuditEventsStreamingHeadersCreateInputBuilder();
    }

    public static GitLabAuditEventsStreamingHeadersCreateInputBuilder builder(final GitLabAuditEventsStreamingHeadersCreateInput from) {
        return new GitLabAuditEventsStreamingHeadersCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .key(from.key())
                .value(from.value())
                .destinationId(from.destinationId())
                .active(from.active());
    }

    public GitLabAuditEventsStreamingHeadersCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersCreateInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersCreateInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersCreateInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersCreateInput build() {
        return new GitLabAuditEventsStreamingHeadersCreateInput(clientMutationId, key, value, destinationId, active);
    }
}
