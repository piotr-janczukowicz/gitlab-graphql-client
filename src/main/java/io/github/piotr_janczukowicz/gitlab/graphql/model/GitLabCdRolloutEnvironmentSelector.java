package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdRolloutEnvironmentSelector {

    Instant createdAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> deployments(
            Paging paging, Function<GitLabCdDeploymentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R environment(Function<GitLabCdEnvironmentSelector, R> selection);

    @Nullable Instant finishedAt();

    String id();

    int position();

    <R extends @Nullable Object> @Nullable R rollout(Function<GitLabCdRolloutSelector, R> selection);

    @Nullable Instant startedAt();

    GitLabCdRolloutEnvironmentState state();

    Instant updatedAt();
}
