package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAlertManagementAlertSelector {

    <R extends @Nullable Object> Connection<R> assignees(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable Instant createdAt();

    @Nullable String description();

    @Nullable GitLabJson details();

    String detailsUrl();

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    @Nullable Instant endedAt();

    <R extends @Nullable Object> @Nullable R environment(Function<GitLabEnvironmentSelector, R> selection);

    @Nullable Integer eventCount();

    List<String> hosts();

    String id();

    String iid();

    <R extends @Nullable Object> @Nullable R issue(Function<GitLabIssueSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "13.10")
    @Nullable String issueIid();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.0")
    @Nullable String metricsDashboardUrl();

    @Nullable String monitoringTool();

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabAlertManagementAlertNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.3")
    <R extends @Nullable Object> @Nullable R prometheusAlert(Function<GitLabPrometheusAlertSelector, R> selection);

    @Nullable String runbook();

    @Nullable String service();

    @Nullable GitLabAlertManagementSeverity severity();

    @Nullable Instant startedAt();

    @Nullable GitLabAlertManagementStatus status();

    @Nullable String title();

    <R extends @Nullable Object> Connection<R> todos(
            Paging paging, GitLabAlertManagementAlertTodosFilter filter, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> todos(Paging paging, Function<GitLabTodoSelector, R> selection);

    @Nullable Instant updatedAt();

    String webUrl();
}
