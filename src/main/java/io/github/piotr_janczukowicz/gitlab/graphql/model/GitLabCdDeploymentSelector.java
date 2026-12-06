package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdDeploymentSelector {

    Instant createdAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> deploymentTransitions(
            Paging paging, Function<GitLabCdDeploymentTransitionSelector, R> selection);

    @Nullable Instant finishedAt();

    String id();

    <R extends @Nullable Object> @Nullable R rolloutEnvironment(
            Function<GitLabCdRolloutEnvironmentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R service(Function<GitLabCdServiceSelector, R> selection);

    @Nullable Instant startedAt();

    GitLabCdDeploymentState state();

    Instant updatedAt();
}
