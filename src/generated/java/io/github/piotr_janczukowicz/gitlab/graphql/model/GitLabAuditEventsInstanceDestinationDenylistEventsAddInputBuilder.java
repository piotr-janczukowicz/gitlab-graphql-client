package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder {

    private String clientMutationId;
    private String destinationId;
    private List<String> eventTypeFilters;

    private GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder() {}

    public static GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder builder() {
        return new GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder();
    }

    public static GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder builder(final GitLabAuditEventsInstanceDestinationDenylistEventsAddInput from) {
        return new GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationId(from.destinationId())
                .eventTypeFilters(from.eventTypeFilters());
    }

    public GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationDenylistEventsAddInput build() {
        return new GitLabAuditEventsInstanceDestinationDenylistEventsAddInput(clientMutationId, destinationId, eventTypeFilters);
    }
}
