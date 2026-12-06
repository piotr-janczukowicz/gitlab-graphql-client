package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEpicListSelector {

    @Nullable Boolean collapsed();

    <R extends @Nullable Object> Connection<R> epics(
            Paging paging, GitLabEpicListEpicsFilter filter, Function<GitLabEpicSelector, R> selection);

    <R extends @Nullable Object> Connection<R> epics(Paging paging, Function<GitLabEpicSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R label(Function<GitLabLabelSelector, R> selection);

    String listType();

    <R extends @Nullable Object> @Nullable R metadata(Function<GitLabEpicListMetadataSelector, R> selection);

    @Nullable Integer position();

    String title();
}
