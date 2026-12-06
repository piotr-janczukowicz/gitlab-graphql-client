package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder {

    private String clientMutationId;
    private String namespaceFilterId;

    private GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder() {}

    public static GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder builder() {
        return new GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder();
    }

    public static GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder builder(final GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInput from) {
        return new GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceFilterId(from.namespaceFilterId());
    }

    public GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInputBuilder namespaceFilterId(final String namespaceFilterId) {
        this.namespaceFilterId = namespaceFilterId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInput build() {
        return new GitLabAuditEventsGroupDestinationNamespaceFilterDeleteInput(clientMutationId, namespaceFilterId);
    }
}
