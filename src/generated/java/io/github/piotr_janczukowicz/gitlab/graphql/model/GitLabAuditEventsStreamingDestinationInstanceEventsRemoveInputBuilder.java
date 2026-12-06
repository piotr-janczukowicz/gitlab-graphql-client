package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder {

    private String clientMutationId;
    private List<String> eventTypeFilters;
    private String destinationId;

    private GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder() {}

    public static GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder builder() {
        return new GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder();
    }

    public static GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder builder(final GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInput from) {
        return new GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .eventTypeFilters(from.eventTypeFilters())
                .destinationId(from.destinationId());
    }

    public GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInput build() {
        return new GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInput(clientMutationId, eventTypeFilters, destinationId);
    }
}
