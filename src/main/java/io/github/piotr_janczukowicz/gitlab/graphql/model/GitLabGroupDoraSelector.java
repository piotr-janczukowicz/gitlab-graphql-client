package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGroupDoraSelector {

    <R extends @Nullable Object> List<R> metrics(
            GitLabGroupDoraMetricsFilter filter, Function<GitLabDoraMetricSelector, R> selection);

    <R extends @Nullable Object> List<R> metrics(Function<GitLabDoraMetricSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(
            LocalDate startDate,
            LocalDate endDate,
            Paging paging,
            GitLabGroupDoraProjectsFilter filter,
            Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(
            LocalDate startDate, LocalDate endDate, Paging paging, Function<GitLabProjectSelector, R> selection);
}
