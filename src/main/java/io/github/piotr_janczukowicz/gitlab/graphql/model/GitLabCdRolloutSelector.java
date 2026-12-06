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
public interface GitLabCdRolloutSelector {

    <R extends @Nullable Object> @Nullable R application(Function<GitLabCdApplicationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R applicationFlowDefinition(
            Function<GitLabCdApplicationFlowDefinitionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean awaitingApproval();

    Instant createdAt();

    @Nullable Instant finishedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> gates(Function<GitLabCdRolloutGateSelector, R> selection);

    String id();

    int iid();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> rolloutEnvironments(
            Paging paging, Function<GitLabCdRolloutEnvironmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> rolloutSteps(Function<GitLabCdRolloutStepSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> rolloutTransitions(
            Paging paging, Function<GitLabCdRolloutTransitionSelector, R> selection);

    @Nullable Instant startedAt();

    GitLabCdRolloutState state();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R triggeredByUser(Function<GitLabUserCoreSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R versionSet(Function<GitLabCdVersionSetSelector, R> selection);

    @Nullable String workflowRef();
}
