package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsStreamingHeadersDestroyInputBuilder {

    private String clientMutationId;
    private String headerId;

    private GitLabAuditEventsStreamingHeadersDestroyInputBuilder() {}

    public static GitLabAuditEventsStreamingHeadersDestroyInputBuilder builder() {
        return new GitLabAuditEventsStreamingHeadersDestroyInputBuilder();
    }

    public static GitLabAuditEventsStreamingHeadersDestroyInputBuilder builder(final GitLabAuditEventsStreamingHeadersDestroyInput from) {
        return new GitLabAuditEventsStreamingHeadersDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .headerId(from.headerId());
    }

    public GitLabAuditEventsStreamingHeadersDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersDestroyInputBuilder headerId(final String headerId) {
        this.headerId = headerId;
        return this;
    }

    public GitLabAuditEventsStreamingHeadersDestroyInput build() {
        return new GitLabAuditEventsStreamingHeadersDestroyInput(clientMutationId, headerId);
    }
}
