package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder {

    private String clientMutationId;
    private String destinationId;
    private List<String> eventTypeFilters;

    private GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder() {}

    public static GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder builder() {
        return new GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder();
    }

    public static GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder builder(final GitLabAuditEventsGroupDestinationDenylistEventsAddInput from) {
        return new GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationId(from.destinationId())
                .eventTypeFilters(from.eventTypeFilters());
    }

    public GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationDenylistEventsAddInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsGroupDestinationDenylistEventsAddInput build() {
        return new GitLabAuditEventsGroupDestinationDenylistEventsAddInput(clientMutationId, destinationId, eventTypeFilters);
    }
}
