package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder {

    private String clientMutationId;
    private List<String> eventTypeFilters;
    private String destinationId;

    private GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder() {}

    public static GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder builder() {
        return new GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder();
    }

    public static GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder builder(final GitLabAuditEventsStreamingDestinationEventsRemoveInput from) {
        return new GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .eventTypeFilters(from.eventTypeFilters())
                .destinationId(from.destinationId());
    }

    public GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationEventsRemoveInput build() {
        return new GitLabAuditEventsStreamingDestinationEventsRemoveInput(clientMutationId, eventTypeFilters, destinationId);
    }
}
