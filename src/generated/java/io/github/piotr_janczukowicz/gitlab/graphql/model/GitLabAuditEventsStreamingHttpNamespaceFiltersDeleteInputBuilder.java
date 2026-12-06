package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder {

    private String clientMutationId;
    private String namespaceFilterId;

    private GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder() {}

    public static GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder builder() {
        return new GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder();
    }

    public static GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder builder(final GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInput from) {
        return new GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceFilterId(from.namespaceFilterId());
    }

    public GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInputBuilder namespaceFilterId(final String namespaceFilterId) {
        this.namespaceFilterId = namespaceFilterId;
        return this;
    }

    public GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInput build() {
        return new GitLabAuditEventsStreamingHttpNamespaceFiltersDeleteInput(clientMutationId, namespaceFilterId);
    }
}
