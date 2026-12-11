package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionBudgetCapsSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Double dailyCap();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean dailyCapEnabled();

    @Nullable Double flatUserCap();

    @Nullable Boolean flatUserCapEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R spendProfile(
            String id, Function<GitLabSubscriptionSpendProfileSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> spendProfiles(Function<GitLabSubscriptionSpendProfileSelector, R> selection);

    @Nullable Double subscriptionCap();

    @Nullable Boolean subscriptionCapEnabled();

    <R extends @Nullable Object> Connection<R> userOverrides(
            Paging paging,
            GitLabSubscriptionBudgetCapsUserOverridesFilter filter,
            Function<GitLabSubscriptionBudgetCapUserOverrideSelector, R> selection);

    <R extends @Nullable Object> Connection<R> userOverrides(
            Paging paging, Function<GitLabSubscriptionBudgetCapUserOverrideSelector, R> selection);
}
