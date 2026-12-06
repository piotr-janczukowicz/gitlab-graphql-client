package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdEnvironmentSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> applications(
            Paging paging, Function<GitLabCdEnvironmentApplicationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int applicationsCount();

    Instant createdAt();

    @Nullable String description();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> environmentDriverBindings(
            Paging paging, Function<GitLabCdEnvironmentDriverBindingSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabCdServiceHealth healthStatus();

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R latestFinishedRolloutEnvironment(
            Function<GitLabCdRolloutEnvironmentSelector, R> selection);

    String name();

    <R extends @Nullable Object> @Nullable R organization(Function<GitLabOrganizationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> rolloutEnvironments(
            Paging paging, Function<GitLabCdRolloutEnvironmentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> serviceEnvironmentHealths(
            Paging paging, Function<GitLabCdServiceEnvironmentHealthSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int servicesCount();

    GitLabCdEnvironmentTier tier();

    Instant updatedAt();
}
