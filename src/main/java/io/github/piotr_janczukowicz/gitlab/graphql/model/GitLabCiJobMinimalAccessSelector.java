package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiJobMinimalAccessSelector {

    boolean active();

    boolean allowFailure();

    <R extends @Nullable Object> Connection<R> artifacts(
            Paging paging, Function<GitLabCiJobArtifactSelector, R> selection);

    @Nullable String browseArtifactsPath();

    @Nullable Boolean canPlayJob();

    @Nullable Boolean cancelable();

    @Nullable String commitPath();

    @Nullable Double coverage();

    @Nullable Instant createdAt();

    boolean createdByTag();

    <R extends @Nullable Object> @Nullable R detailedStatus(Function<GitLabDetailedStatusSelector, R> selection);

    @Nullable Integer duration();

    @Nullable Instant erasedAt();

    @Nullable Integer exitCode();

    @Nullable String failureMessage();

    @Nullable Instant finishedAt();

    @Nullable String id();

    @Nullable GitLabCiJobKind kind();

    @Nullable Boolean manualJob();

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R pipeline(Function<GitLabPipelineInterfaceSelector, R> selection);

    @Nullable String playPath();

    @Nullable Boolean playable();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectInterfaceSelector, R> selection);

    @Nullable Instant queuedAt();

    @Nullable Double queuedDuration();

    @Nullable String refName();

    @Nullable String refPath();

    @Nullable Boolean retried();

    @Nullable String retryPath();

    @Nullable Boolean retryable();

    <R extends @Nullable Object> @Nullable R runner(Function<GitLabCiRunnerSelector, R> selection);

    @Nullable Boolean scheduled();

    @Nullable Instant scheduledAt();

    @Nullable String schedulingType();

    String shortSha();

    @Nullable String source();

    <R extends @Nullable Object> @Nullable R stage(Function<GitLabCiStageSelector, R> selection);

    @Nullable Instant startedAt();

    @Nullable GitLabCiJobStatus status();

    boolean stuck();

    List<String> tags();

    <R extends @Nullable Object> @Nullable R trace(Function<GitLabCiJobTraceSelector, R> selection);

    @Nullable Boolean triggered();

    <R extends @Nullable Object> @Nullable R userPermissions(Function<GitLabJobPermissionsSelector, R> selection);

    @Nullable String webPath();
}
