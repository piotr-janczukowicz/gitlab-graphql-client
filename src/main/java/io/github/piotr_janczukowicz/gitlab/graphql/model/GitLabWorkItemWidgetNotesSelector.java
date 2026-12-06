package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetNotesSelector {

    @Nullable Boolean discussionLocked();

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging,
            GitLabWorkItemWidgetNotesDiscussionsFilter filter,
            Function<GitLabDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabWorkItemWidgetNotesNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
