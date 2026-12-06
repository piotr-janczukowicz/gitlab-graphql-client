package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionUsageUserSelector {

    @Nullable String avatarUrl();

    <R extends @Nullable Object> @Nullable R blockedStatus(
            Function<GitLabSubscriptionUsageBlockedStatusSelector, R> selection);

    @Nullable String entityType();

    <R extends @Nullable Object> Connection<R> events(
            Paging paging,
            GitLabSubscriptionUsageUserEventsFilter filter,
            Function<GitLabSubscriptionUsageUserEventSelector, R> selection);

    <R extends @Nullable Object> Connection<R> events(
            Paging paging, Function<GitLabSubscriptionUsageUserEventSelector, R> selection);

    String id();

    String name();

    <R extends @Nullable Object> @Nullable R usage(Function<GitLabSubscriptionUsageUserUsageSelector, R> selection);

    <R extends @Nullable Object> List<R> usedFlowTypes(
            GitLabSubscriptionUsageUserUsedFlowTypesFilter filter,
            Function<GitLabSubscriptionUsageFlowTypeInfoSelector, R> selection);

    <R extends @Nullable Object> List<R> usedFlowTypes(
            Function<GitLabSubscriptionUsageFlowTypeInfoSelector, R> selection);

    String username();
}
