package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder {

    private String clientMutationId;
    private String destinationId;
    private String groupPath;
    private String projectPath;

    private GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder() {}

    public static GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder builder() {
        return new GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder();
    }

    public static GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder builder(final GitLabAuditEventsStreamingHttpNamespaceFiltersAddInput from) {
        return new GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationId(from.destinationId())
                .groupPath(from.groupPath())
                .projectPath(from.projectPath());
    }

    public GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAuditEventsStreamingHttpNamespaceFiltersAddInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAuditEventsStreamingHttpNamespaceFiltersAddInput build() {
        return new GitLabAuditEventsStreamingHttpNamespaceFiltersAddInput(clientMutationId, destinationId, groupPath, projectPath);
    }
}
