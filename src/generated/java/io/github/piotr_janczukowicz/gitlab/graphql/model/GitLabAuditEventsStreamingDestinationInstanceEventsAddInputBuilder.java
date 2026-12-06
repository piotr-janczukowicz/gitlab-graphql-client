package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder {

    private String clientMutationId;
    private List<String> eventTypeFilters;
    private String destinationId;

    private GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder() {}

    public static GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder builder() {
        return new GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder();
    }

    public static GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder builder(final GitLabAuditEventsStreamingDestinationInstanceEventsAddInput from) {
        return new GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .eventTypeFilters(from.eventTypeFilters())
                .destinationId(from.destinationId());
    }

    public GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationInstanceEventsAddInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationInstanceEventsAddInput build() {
        return new GitLabAuditEventsStreamingDestinationInstanceEventsAddInput(clientMutationId, eventTypeFilters, destinationId);
    }
}
