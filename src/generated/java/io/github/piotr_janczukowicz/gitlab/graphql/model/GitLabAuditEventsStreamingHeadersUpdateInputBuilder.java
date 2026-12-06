package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsStreamingHeadersUpdateInputBuilder {

    private String clientMutationId;
    private String headerId;
    private String key;
    private String value;
    private Boolean active;

    private GitLabAuditEventsStreamingHeadersUpdateInputBuilder() {}

    public static GitLabAuditEventsStreamingHeadersUpdateInputBuilder builder() {
        return new GitLabAuditEventsStreamingHeadersUpdateInputBuilder();
    }

    public static GitLabAuditEventsStreamingHeadersUpdateInputBuilder builder(final GitLabAuditEventsStreamingHeadersUpdateInput from) {
        return new GitLabAuditEventsStreamingHeadersUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .headerId(from.headerId())
                .key(from.key())
                .value(from.value())
                .active(from.active());
    }

    public GitLabAuditEventsStreamingHeadersUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersUpdateInputBuilder headerId(final String headerId) {
        this.headerId = headerId;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersUpdateInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersUpdateInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersUpdateInput build() {
        return new GitLabAuditEventsStreamingHeadersUpdateInput(clientMutationId, headerId, key, value, active);
    }
}
