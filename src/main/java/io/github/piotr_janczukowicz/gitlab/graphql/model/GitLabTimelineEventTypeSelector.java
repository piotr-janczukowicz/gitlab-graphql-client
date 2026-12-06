package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTimelineEventTypeSelector {

    String action();

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    boolean editable();

    String id();

    <R extends @Nullable Object> R incident(Function<GitLabIssueSelector, R> selection);

    @Nullable String note();

    @Nullable String noteHtml();

    Instant occurredAt();

    <R extends @Nullable Object> @Nullable R promotedFromNote(Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> timelineEventTags(
            Paging paging, Function<GitLabTimelineEventTagTypeSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R updatedByUser(Function<GitLabUserCoreSelector, R> selection);
}
