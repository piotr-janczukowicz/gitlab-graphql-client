package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder {

    private String clientMutationId;
    private List<String> eventTypeFilters;
    private String destinationId;

    private GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder() {}

    public static GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder builder() {
        return new GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder();
    }

    public static GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder builder(final GitLabAuditEventsGroupDestinationEventsDeleteInput from) {
        return new GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .eventTypeFilters(from.eventTypeFilters())
                .destinationId(from.destinationId());
    }

    public GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsGroupDestinationEventsDeleteInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationEventsDeleteInput build() {
        return new GitLabAuditEventsGroupDestinationEventsDeleteInput(clientMutationId, eventTypeFilters, destinationId);
    }
}
