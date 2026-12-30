package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiJobSelector {

    boolean active();

    boolean allowFailure();

    <R extends @Nullable Object> Connection<R> artifacts(
            Paging paging, Function<GitLabCiJobArtifactSelector, R> selection);

    @Nullable String browseArtifactsPath();

    boolean canPlayJob();

    boolean cancelable();

    @Nullable String commitPath();

    @Nullable Double coverage();

    Instant createdAt();

    boolean createdByTag();

    <R extends @Nullable Object> @Nullable R detailedStatus(Function<GitLabDetailedStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R downstreamPipeline(Function<GitLabPipelineSelector, R> selection);

    @Nullable Integer duration();

    @Nullable Instant erasedAt();

    @Nullable Integer exitCode();

    @Nullable String expandedEnvironmentName();

    @Nullable String failureMessage();

    @Nullable Instant finishedAt();

    @Nullable Boolean hasOutdatedDeployment();

    @Nullable String id();

    <R extends @Nullable Object> List<R> inputs(Function<GitLabCiInputsFieldSelector, R> selection);

    <R extends @Nullable Object> List<R> inputsSpec(Function<GitLabCiInputsSpecSelector, R> selection);

    @Nullable String jobDescription();

    GitLabCiJobKind kind();

    @Nullable Boolean manualJob();

    <R extends @Nullable Object> Connection<R> manualVariables(
            Paging paging, Function<GitLabCiManualVariableSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> needs(Paging paging, Function<GitLabCiBuildNeedSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pipeline(Function<GitLabPipelineInterfaceSelector, R> selection);

    @Nullable String playPath();

    boolean playable();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.2")
    <R extends @Nullable Object> Connection<R> previousStageJobs(
            Paging paging, Function<GitLabCiJobSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.4")
    <R extends @Nullable Object> Connection<R> previousStageJobsOrNeeds(
            Paging paging, Function<GitLabJobNeedUnionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Instant queuedAt();

    @Nullable Double queuedDuration();

    @Nullable String refName();

    @Nullable String refPath();

    @Nullable Boolean retried();

    @Nullable String retryPath();

    boolean retryable();

    <R extends @Nullable Object> @Nullable R runner(Function<GitLabCiRunnerSelector, R> selection);

    <R extends @Nullable Object> @Nullable R runnerManager(Function<GitLabCiRunnerManagerSelector, R> selection);

    boolean scheduled();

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

    @Nullable String userId();

    <R extends @Nullable Object> R userPermissions(Function<GitLabJobPermissionsSelector, R> selection);

    @Nullable String webPath();
}
