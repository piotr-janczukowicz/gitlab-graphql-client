package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowScheduleTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerLastRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerRunStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSessionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSessionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsWorkflowSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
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

final class GitLabAiFlowTriggerTypeSelectorImpl implements GitLabAiFlowTriggerTypeSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabAiFlowTriggerTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiCatalogItemConsumer(
            final Function<GitLabAiCatalogItemConsumerSelector, R> selection) {
        return cursor.object(
                "aiCatalogItemConsumer", child -> selection.apply(new GitLabAiCatalogItemConsumerSelectorImpl(child)));
    }

    @Override
    public @Nullable String configPath() {
        return cursor.scalar("configPath", LeafType.STRING);
    }

    @Override
    public @Nullable String configUrl() {
        return cursor.scalar("configUrl", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public List<Integer> eventTypes() {
        return cursor.requiredScalarList("eventTypes", LeafType.INT);
    }

    @Override
    public @Nullable GitLabJson filter() {
        return cursor.scalar("filter", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> flowSchedules(
            final Paging paging, final Function<GitLabAiFlowScheduleTypeSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "flowSchedules",
                child -> selection.apply(new GitLabAiFlowScheduleTypeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()));
    }

    @Override
    public GitLabJson goals() {
        return cursor.requiredScalar("goals", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastRun(
            final Function<GitLabAiFlowTriggerLastRunSelector, R> selection) {
        return cursor.object("lastRun", child -> selection.apply(new GitLabAiFlowTriggerLastRunSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabJson precondition() {
        return cursor.scalar("precondition", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public boolean readyMergeRequestsOnFinish() {
        return cursor.requiredScalar("readyMergeRequestsOnFinish", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R runStats(
            final Function<GitLabAiFlowTriggerRunStatsSelector, R> selection) {
        return cursor.object("runStats", child -> selection.apply(new GitLabAiFlowTriggerRunStatsSelectorImpl(child)));
    }

    @Override
    public int runningCount() {
        return cursor.requiredScalar("runningCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sessions(
            final Paging paging,
            final GitLabAiFlowTriggerTypeSessionsFilter filter,
            final Function<GitLabDuoWorkflowSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "sessions",
                child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("statuses", "[DuoWorkflowStatus!]", filter.statuses(), GitLabDuoWorkflowStatus::value),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of("createdAfter", "Time", filter.createdAfter()),
                Argument.of("createdBefore", "Time", filter.createdBefore()),
                Argument.of("sort", "DuoWorkflowsWorkflowSort", filter.sort(), GitLabDuoWorkflowsWorkflowSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sessions(
            final Paging paging, final Function<GitLabDuoWorkflowSelector, R> selection) {
        return sessions(
                paging, GitLabAiFlowTriggerTypeSessionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String statusOnFinish() {
        return cursor.scalar("statusOnFinish", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
