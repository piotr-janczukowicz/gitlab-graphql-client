package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabTimelineEventCreateInputBuilder {

    private String clientMutationId;
    private String incidentId;
    private String note;
    private Instant occurredAt;
    private List<String> timelineEventTagNames;

    private GitLabTimelineEventCreateInputBuilder() {}

    public static GitLabTimelineEventCreateInputBuilder builder() {
        return new GitLabTimelineEventCreateInputBuilder();
    }

    public static GitLabTimelineEventCreateInputBuilder builder(final GitLabTimelineEventCreateInput from) {
        return new GitLabTimelineEventCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .incidentId(from.incidentId())
                .note(from.note())
                .occurredAt(from.occurredAt())
                .timelineEventTagNames(from.timelineEventTagNames());
    }

    public GitLabTimelineEventCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTimelineEventCreateInputBuilder incidentId(final String incidentId) {
        this.incidentId = incidentId;
        return this;
    }

    public GitLabTimelineEventCreateInputBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabTimelineEventCreateInputBuilder occurredAt(final Instant occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    public GitLabTimelineEventCreateInputBuilder timelineEventTagNames(final List<String> timelineEventTagNames) {
        this.timelineEventTagNames = timelineEventTagNames;
        return this;
    }

    public GitLabTimelineEventCreateInput build() {
        return new GitLabTimelineEventCreateInput(clientMutationId, incidentId, note, occurredAt, timelineEventTagNames);
    }
}
