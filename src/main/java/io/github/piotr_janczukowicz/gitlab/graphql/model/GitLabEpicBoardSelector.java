package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEpicBoardSelector {

    @Nullable Boolean displayColors();

    @Nullable Boolean hideBacklogList();

    @Nullable Boolean hideClosedList();

    String id();

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lists(
            Paging paging, GitLabEpicBoardListsFilter filter, Function<GitLabEpicListSelector, R> selection);

    <R extends @Nullable Object> Connection<R> lists(Paging paging, Function<GitLabEpicListSelector, R> selection);

    @Nullable String name();

    String webPath();

    String webUrl();
}
