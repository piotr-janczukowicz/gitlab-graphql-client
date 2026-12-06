package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder {

    private String clientMutationId;
    private List<String> eventTypeFilters;
    private String destinationId;

    private GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder() {}

    public static GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder builder() {
        return new GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder();
    }

    public static GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder builder(final GitLabAuditEventsInstanceDestinationEventsDeleteInput from) {
        return new GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .eventTypeFilters(from.eventTypeFilters())
                .destinationId(from.destinationId());
    }

    public GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder eventTypeFilters(final List<String> eventTypeFilters) {
        this.eventTypeFilters = eventTypeFilters;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationEventsDeleteInputBuilder destinationId(final String destinationId) {
        this.destinationId = destinationId;
        return this;
    }

    public GitLabAuditEventsInstanceDestinationEventsDeleteInput build() {
        return new GitLabAuditEventsInstanceDestinationEventsDeleteInput(clientMutationId, eventTypeFilters, destinationId);
    }
}
