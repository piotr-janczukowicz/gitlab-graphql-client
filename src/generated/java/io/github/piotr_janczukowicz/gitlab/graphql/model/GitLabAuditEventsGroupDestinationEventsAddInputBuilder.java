package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsGroupDestinationEventsAddInputBuilder {

    private String clientMutationId;
    private List<String> eventTypeFilters;
    private String destinationId;

    private GitLabAuditEventsGroupDestinationEventsAddInputBuilder() {}

    public static GitLabAuditEventsGroupDestinationEventsAddInputBuilder builder() {
        return new GitLabAuditEventsGroupDestinationEventsAddInputBuilder();
    }

    public static GitLabAuditEventsGroupDestinationEventsAddInputBuilder builder(final GitLabAuditEventsGroupDestinationEventsAddInput from) {
        return new GitLabAuditEventsGroupDestinationEventsAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .eventTypeFilters(from.eventTypeFilters())
                .destinationId(from.destinationId());
    }

    public GitLabAuditEventsGroupDestinationEventsAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationEventsAddInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsGroupDestinationEventsAddInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationEventsAddInput build() {
        return new GitLabAuditEventsGroupDestinationEventsAddInput(clientMutationId, eventTypeFilters, destinationId);
    }
}
