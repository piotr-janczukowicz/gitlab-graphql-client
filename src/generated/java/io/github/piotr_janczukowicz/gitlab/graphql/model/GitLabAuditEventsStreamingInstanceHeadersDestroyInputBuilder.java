package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder {

    private String clientMutationId;
    private String headerId;

    private GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder() {}

    public static GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder builder() {
        return new GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder();
    }

    public static GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder builder(final GitLabAuditEventsStreamingInstanceHeadersDestroyInput from) {
        return new GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .headerId(from.headerId());
    }

    public GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersDestroyInputBuilder headerId(final String headerId) {
        this.headerId = headerId;
        return this;
    }

    public GitLabAuditEventsStreamingInstanceHeadersDestroyInput build() {
        return new GitLabAuditEventsStreamingInstanceHeadersDestroyInput(clientMutationId, headerId);
    }
}
