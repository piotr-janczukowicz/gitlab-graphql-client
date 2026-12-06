package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsStreamingDestinationEventsAddInputBuilder {

    private String clientMutationId;
    private List<String> eventTypeFilters;
    private String destinationId;

    private GitLabAuditEventsStreamingDestinationEventsAddInputBuilder() {}

    public static GitLabAuditEventsStreamingDestinationEventsAddInputBuilder builder() {
        return new GitLabAuditEventsStreamingDestinationEventsAddInputBuilder();
    }

    public static GitLabAuditEventsStreamingDestinationEventsAddInputBuilder builder(final GitLabAuditEventsStreamingDestinationEventsAddInput from) {
        return new GitLabAuditEventsStreamingDestinationEventsAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .eventTypeFilters(from.eventTypeFilters())
                .destinationId(from.destinationId());
    }

    public GitLabAuditEventsStreamingDestinationEventsAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationEventsAddInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationEventsAddInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationEventsAddInput build() {
        return new GitLabAuditEventsStreamingDestinationEventsAddInput(clientMutationId, eventTypeFilters, destinationId);
    }
}
