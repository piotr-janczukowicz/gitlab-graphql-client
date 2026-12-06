package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsInstanceDestinationEventsAddInputBuilder {

    private String clientMutationId;
    private List<String> eventTypeFilters;
    private String destinationId;

    private GitLabAuditEventsInstanceDestinationEventsAddInputBuilder() {}

    public static GitLabAuditEventsInstanceDestinationEventsAddInputBuilder builder() {
        return new GitLabAuditEventsInstanceDestinationEventsAddInputBuilder();
    }

    public static GitLabAuditEventsInstanceDestinationEventsAddInputBuilder builder(final GitLabAuditEventsInstanceDestinationEventsAddInput from) {
        return new GitLabAuditEventsInstanceDestinationEventsAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .eventTypeFilters(from.eventTypeFilters())
                .destinationId(from.destinationId());
    }

    public GitLabAuditEventsInstanceDestinationEventsAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationEventsAddInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationEventsAddInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationEventsAddInput build() {
        return new GitLabAuditEventsInstanceDestinationEventsAddInput(clientMutationId, eventTypeFilters, destinationId);
    }
}
