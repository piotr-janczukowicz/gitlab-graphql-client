package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder {

    private String clientMutationId;
    private String headerId;
    private String key;
    private String value;
    private Boolean active;

    private GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder() {}

    public static GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder builder() {
        return new GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder();
    }

    public static GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder builder(final GitLabAuditEventsStreamingInstanceHeadersUpdateInput from) {
        return new GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .headerId(from.headerId())
                .key(from.key())
                .value(from.value())
                .active(from.active());
    }

    public GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder headerId(final String headerId) {
        this.headerId = headerId;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersUpdateInput build() {
        return new GitLabAuditEventsStreamingInstanceHeadersUpdateInput(clientMutationId, headerId, key, value, active);
    }
}
