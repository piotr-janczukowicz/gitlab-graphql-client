package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder {

    private String clientMutationId;
    private String destinationId;
    private String namespacePath;

    private GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder() {}

    public static GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder builder() {
        return new GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder();
    }

    public static GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder builder(final GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInput from) {
        return new GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationId(from.destinationId())
                .namespacePath(from.namespacePath());
    }

    public GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInput build() {
        return new GitLabAuditEventsInstanceDestinationNamespaceFilterCreateInput(clientMutationId, destinationId, namespacePath);
    }
}
