package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder {

    private String clientMutationId;
    private String namespaceFilterId;

    private GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder() {}

    public static GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder builder() {
        return new GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder();
    }

    public static GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder builder(final GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInput from) {
        return new GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceFilterId(from.namespaceFilterId());
    }

    public GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInputBuilder namespaceFilterId(final String namespaceFilterId) {
        this.namespaceFilterId = namespaceFilterId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInput build() {
        return new GitLabAuditEventsInstanceDestinationNamespaceFilterDeleteInput(clientMutationId, namespaceFilterId);
    }
}
