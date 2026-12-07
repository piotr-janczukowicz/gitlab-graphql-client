package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTodoSelector {

    GitLabTodoActionEnum action();

    <R extends @Nullable Object> R author(Function<GitLabUserCoreSelector, R> selection);

    String body();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    String id();

    @Nullable String memberAccessType();

    <R extends @Nullable Object> @Nullable R note(Function<GitLabNoteSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R pipeline(Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String reviewId();

    @Nullable Instant snoozedUntil();

    GitLabTodoStateEnum state();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.4")
    <R extends @Nullable Object> R target(Function<GitLabTodoableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R targetEntity(Function<GitLabTodoableSelector, R> selection);

    GitLabTodoTargetEnum targetType();

    @Nullable String targetUrl();

    @Nullable String transferFailedRetryUrl();

    @Nullable String transferFailureReason();
}
