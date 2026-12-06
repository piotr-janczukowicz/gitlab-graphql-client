package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder {

    private String clientMutationId;
    private String destinationId;
    private List<String> eventTypeFilters;

    private GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder() {}

    public static GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder builder() {
        return new GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder();
    }

    public static GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder builder(final GitLabAuditEventsGroupDestinationDenylistEventsDeleteInput from) {
        return new GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationId(from.destinationId())
                .eventTypeFilters(from.eventTypeFilters());
    }

    public GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsGroupDestinationDenylistEventsDeleteInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsGroupDestinationDenylistEventsDeleteInput build() {
        return new GitLabAuditEventsGroupDestinationDenylistEventsDeleteInput(clientMutationId, destinationId, eventTypeFilters);
    }
}
