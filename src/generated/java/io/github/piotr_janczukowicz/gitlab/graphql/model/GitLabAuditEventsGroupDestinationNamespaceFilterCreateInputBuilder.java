package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder {

    private String clientMutationId;
    private String destinationId;
    private String namespacePath;

    private GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder() {}

    public static GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder builder() {
        return new GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder();
    }

    public static GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder builder(final GitLabAuditEventsGroupDestinationNamespaceFilterCreateInput from) {
        return new GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationId(from.destinationId())
                .namespacePath(from.namespacePath());
    }

    public GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationNamespaceFilterCreateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabAuditEventsGroupDestinationNamespaceFilterCreateInput build() {
        return new GitLabAuditEventsGroupDestinationNamespaceFilterCreateInput(clientMutationId, destinationId, namespacePath);
    }
}
