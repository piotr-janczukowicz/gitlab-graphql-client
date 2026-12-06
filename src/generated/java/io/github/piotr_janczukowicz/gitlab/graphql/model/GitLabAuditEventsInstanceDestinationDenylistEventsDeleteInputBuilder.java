package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder {

    private String clientMutationId;
    private String destinationId;
    private List<String> eventTypeFilters;

    private GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder() {}

    public static GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder builder() {
        return new GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder();
    }

    public static GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder builder(final GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInput from) {
        return new GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .destinationId(from.destinationId())
                .eventTypeFilters(from.eventTypeFilters());
    }

    public GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInput build() {
        return new GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInput(clientMutationId, destinationId, eventTypeFilters);
    }
}
