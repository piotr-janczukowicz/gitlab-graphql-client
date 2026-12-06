package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPipelineScheduleSelector {

    boolean active();

    Instant createdAt();

    String cron();

    String cronTimezone();

    @Nullable String description();

    @Nullable String editPath();

    boolean forTag();

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> inputs(
            Paging paging, Function<GitLabCiInputsFieldSelector, R> selection);

    <R extends @Nullable Object> @Nullable R lastPipeline(Function<GitLabPipelineSelector, R> selection);

    @Nullable Instant nextRunAt();

    <R extends @Nullable Object> @Nullable R owner(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Instant realNextRun();

    @Nullable String ref();

    @Nullable String refForDisplay();

    @Nullable String refPath();

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabPipelineSchedulePermissionsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> variables(
            Paging paging, Function<GitLabPipelineScheduleVariableSelector, R> selection);
}
