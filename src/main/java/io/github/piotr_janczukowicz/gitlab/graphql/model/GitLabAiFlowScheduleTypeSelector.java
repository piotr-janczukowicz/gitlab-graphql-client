package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiFlowScheduleTypeSelector {

    boolean active();

    int consecutiveFailureCount();

    Instant createdAt();

    String cron();

    String cronTimezone();

    String description();

    <R extends @Nullable Object> R flowTrigger(Function<GitLabAiFlowTriggerTypeSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R lastRun(Function<GitLabAiFlowScheduleLastRunSelector, R> selection);

    @Nullable Instant nextRunAt();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    Instant updatedAt();
}
