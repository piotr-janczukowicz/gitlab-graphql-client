package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdRolloutStepSelector {

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R environment(Function<GitLabCdEnvironmentSelector, R> selection);

    @Nullable String error();

    @Nullable Instant finishedAt();

    String id();

    @Nullable String name();

    @Nullable GitLabJson params();

    @Nullable String parentPath();

    String path();

    @Nullable Instant startedAt();

    GitLabCdRolloutStepState state();

    String stepType();

    <R extends @Nullable Object> List<R> steps(Function<GitLabCdRolloutStepSelector, R> selection);

    Instant updatedAt();
}
