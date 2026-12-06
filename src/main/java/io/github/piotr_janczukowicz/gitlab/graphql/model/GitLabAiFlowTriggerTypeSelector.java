package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiFlowTriggerTypeSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean active();

    <R extends @Nullable Object> @Nullable R aiCatalogItemConsumer(
            Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    @Nullable String configPath();

    @Nullable String configUrl();

    Instant createdAt();

    String description();

    List<Integer> eventTypes();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabJson filter();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> flowSchedules(
            Paging paging, Function<GitLabAiFlowScheduleTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabJson goals();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R lastRun(Function<GitLabAiFlowTriggerLastRunSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabJson precondition();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readyMergeRequestsOnFinish();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R runStats(Function<GitLabAiFlowTriggerRunStatsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int runningCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> sessions(
            Paging paging,
            GitLabAiFlowTriggerTypeSessionsFilter filter,
            Function<GitLabDuoWorkflowSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> sessions(
            Paging paging, Function<GitLabDuoWorkflowSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String statusOnFinish();

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
