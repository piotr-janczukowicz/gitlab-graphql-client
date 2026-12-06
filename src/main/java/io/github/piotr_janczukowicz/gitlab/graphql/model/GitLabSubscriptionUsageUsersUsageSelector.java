package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionUsageUsersUsageSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Double creditsUsed();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    <R extends @Nullable Object> List<R> dailyUsage(Function<GitLabSubscriptionDailyUsageSelector, R> selection);

    @Nullable Integer totalActiveUsers();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Integer totalUsersUsingCredits();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Integer totalUsersUsingMonthlyCommitment();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Integer totalUsersUsingOverage();

    <R extends @Nullable Object> Connection<R> users(
            Paging paging,
            GitLabSubscriptionUsageUsersUsageUsersFilter filter,
            Function<GitLabSubscriptionUsageUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> users(
            Paging paging, Function<GitLabSubscriptionUsageUserSelector, R> selection);
}
