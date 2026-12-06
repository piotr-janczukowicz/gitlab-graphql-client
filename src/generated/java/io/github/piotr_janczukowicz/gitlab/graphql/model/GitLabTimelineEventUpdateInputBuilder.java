package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabTimelineEventUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String note;
    private Instant occurredAt;
    private List<String> timelineEventTagNames;

    private GitLabTimelineEventUpdateInputBuilder() {}

    public static GitLabTimelineEventUpdateInputBuilder builder() {
        return new GitLabTimelineEventUpdateInputBuilder();
    }

    public static GitLabTimelineEventUpdateInputBuilder builder(final GitLabTimelineEventUpdateInput from) {
        return new GitLabTimelineEventUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .note(from.note())
                .occurredAt(from.occurredAt())
                .timelineEventTagNames(from.timelineEventTagNames());
    }

    public GitLabTimelineEventUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTimelineEventUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTimelineEventUpdateInputBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabTimelineEventUpdateInputBuilder occurredAt(final Instant occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    public GitLabTimelineEventUpdateInputBuilder timelineEventTagNames(final List<String> timelineEventTagNames) {
        this.timelineEventTagNames = timelineEventTagNames;
        return this;
    }

    public GitLabTimelineEventUpdateInput build() {
        return new GitLabTimelineEventUpdateInput(clientMutationId, id, note, occurredAt, timelineEventTagNames);
    }
}
