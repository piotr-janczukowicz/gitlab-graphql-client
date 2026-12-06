package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertTodosFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrometheusAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoTargetEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAlertManagementAlertSelectorImpl implements GitLabAlertManagementAlertSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_ID_NON_NULL_LIST = "[ID!]";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabAlertManagementAlertSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignees(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "assignees",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commenters(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commenters",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson details() {
        return cursor.scalar("details", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public String detailsUrl() {
        return cursor.requiredScalar("detailsUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "discussions",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Instant endedAt() {
        return cursor.scalar("endedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabEnvironmentSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer eventCount() {
        return cursor.scalar("eventCount", LeafType.INT);
    }

    @Override
    public List<String> hosts() {
        return cursor.scalarList("hosts", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.object("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Deprecated(since = "13.10")
    @Override
    public @Nullable String issueIid() {
        return cursor.scalar("issueIid", LeafType.STRING);
    }

    @Deprecated(since = "16.0")
    @Override
    public @Nullable String metricsDashboardUrl() {
        return cursor.scalar("metricsDashboardUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String monitoringTool() {
        return cursor.scalar("monitoringTool", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabAlertManagementAlertNotesFilter filter,
            final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_FILTER, "NotesFilterType", filter.filter(), GitLabNotesFilterType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        return notes(
                paging, GitLabAlertManagementAlertNotesFilterBuilder.builder().build(), selection);
    }

    @Deprecated(since = "17.3")
    @Override
    public <R extends @Nullable Object> @Nullable R prometheusAlert(
            final Function<GitLabPrometheusAlertSelector, R> selection) {
        return cursor.object("prometheusAlert", child -> selection.apply(new GitLabPrometheusAlertSelectorImpl(child)));
    }

    @Override
    public @Nullable String runbook() {
        return cursor.scalar("runbook", LeafType.STRING);
    }

    @Override
    public @Nullable String service() {
        return cursor.scalar("service", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabAlertManagementSeverity severity() {
        return cursor.scalar(
                "severity", LeafType.ofEnum(GitLabAlertManagementSeverity::of, GitLabAlertManagementSeverity.CRITICAL));
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabAlertManagementStatus status() {
        return cursor.scalar(
                "status", LeafType.ofEnum(GitLabAlertManagementStatus::of, GitLabAlertManagementStatus.TRIGGERED));
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> todos(
            final Paging paging,
            final GitLabAlertManagementAlertTodosFilter filter,
            final Function<GitLabTodoSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "todos",
                child -> selection.apply(new GitLabTodoSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("action", "[TodoActionEnum!]", filter.action(), GitLabTodoActionEnum::value),
                Argument.of("authorId", TYPE_ID_NON_NULL_LIST, filter.authorId()),
                Argument.of("projectId", TYPE_ID_NON_NULL_LIST, filter.projectId()),
                Argument.of("groupId", TYPE_ID_NON_NULL_LIST, filter.groupId()),
                Argument.of("state", "[TodoStateEnum!]", filter.state(), GitLabTodoStateEnum::value),
                Argument.of("isSnoozed", "Boolean", filter.isSnoozed()),
                Argument.of("type", "[TodoTargetEnum!]", filter.type(), GitLabTodoTargetEnum::value),
                Argument.of("sort", "TodoSort", filter.sort(), GitLabTodoSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> todos(
            final Paging paging, final Function<GitLabTodoSelector, R> selection) {
        return todos(
                paging, GitLabAlertManagementAlertTodosFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }
}
