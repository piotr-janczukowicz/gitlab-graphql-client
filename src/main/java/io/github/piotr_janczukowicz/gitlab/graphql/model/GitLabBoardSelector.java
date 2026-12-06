package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabBoardSelector {

    <R extends @Nullable Object> @Nullable R assignee(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> Connection<R> epics(
            Paging paging, GitLabBoardEpicsFilter filter, Function<GitLabBoardEpicSelector, R> selection);

    <R extends @Nullable Object> Connection<R> epics(Paging paging, Function<GitLabBoardEpicSelector, R> selection);

    @Nullable Boolean hideBacklogList();

    @Nullable Boolean hideClosedList();

    String id();

    <R extends @Nullable Object> @Nullable R iteration(Function<GitLabIterationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R iterationCadence(Function<GitLabIterationCadenceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lists(
            Paging paging, GitLabBoardListsFilter filter, Function<GitLabBoardListSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lists(Paging paging, Function<GitLabBoardListSelector, R> selection);

    <R extends @Nullable Object> @Nullable R milestone(Function<GitLabMilestoneSelector, R> selection);

    @Nullable String name();

    Instant updatedAt();

    String webPath();

    String webUrl();

    @Nullable Integer weight();
}
