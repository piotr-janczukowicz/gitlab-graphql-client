package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionUserCreditsUsageSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R applicableCaps(
            Function<GitLabSubscriptionUserCreditsUsageApplicableCapsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R blockedStatus(
            Function<GitLabSubscriptionUsageBlockedStatusSelector, R> selection);

    @Nullable Double creditsUsed();

    <R extends @Nullable Object> List<R> dailyUsage(
            Function<GitLabSubscriptionUserCreditsUsageDailyUsageSelector, R> selection);

    boolean enabled();

    @Nullable LocalDate endDate();

    @Nullable Boolean isOutdatedClient();

    @Nullable Instant lastEventTransactionAt();

    <R extends @Nullable Object> List<R> nonBillableUsage(
            Function<GitLabSubscriptionUserCreditsUsageNonBillableUsageSelector, R> selection);

    <R extends @Nullable Object> List<R> products(
            Function<GitLabSubscriptionUserCreditsUsageProductSelector, R> selection);

    @Nullable LocalDate startDate();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    <R extends @Nullable Object> List<R> usedFlowTypes(
            Function<GitLabSubscriptionUsageFlowTypeInfoSelector, R> selection);
}
