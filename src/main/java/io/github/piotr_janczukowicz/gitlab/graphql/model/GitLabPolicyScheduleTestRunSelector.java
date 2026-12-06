package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPolicyScheduleTestRunSelector {

    boolean completed();

    Instant createdAt();

    @Nullable Integer duration();

    @Nullable String errorMessage();

    @Nullable Instant finishedAt();

    String id();

    <R extends @Nullable Object> @Nullable R pipeline(Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Instant startedAt();

    GitLabPolicyScheduleTestRunState state();
}
