package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionUsageSelector {

    <R extends @Nullable Object> @Nullable R budgetCaps(Function<GitLabSubscriptionBudgetCapsSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    boolean canAcceptOverageTerms();

    @Nullable Double creditsUsed();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Double dailyAverage();

    <R extends @Nullable Object> List<R> dailyUsage(
            GitLabSubscriptionUsageDailyUsageFilter filter,
            Function<GitLabSubscriptionDailyUsageSelector, R> selection);

    <R extends @Nullable Object> List<R> dailyUsage(Function<GitLabSubscriptionDailyUsageSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    boolean dapPromoEnabled();

    boolean enabled();

    @Nullable LocalDate endDate();

    @Nullable Boolean isOutdatedClient();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable Instant lastEventTransactionAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    <R extends @Nullable Object> @Nullable R monthlyCommitment(
            Function<GitLabSubscriptionMonthlyCommitmentSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    <R extends @Nullable Object> @Nullable R monthlyWaiver(
            Function<GitLabSubscriptionMonthlyWaiverSelector, R> selection);

    <R extends @Nullable Object> List<R> nonBillableUsage(
            Function<GitLabSubscriptionUsageNonBillableUsageSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    <R extends @Nullable Object> @Nullable R overage(Function<GitLabSubscriptionOverageSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    boolean overageTermsAccepted();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    <R extends @Nullable Object> R paidTierTrial(Function<GitLabSubscriptionPaidTierTrialSelector, R> selection);

    <R extends @Nullable Object> List<R> products(Function<GitLabSubscriptionUsageProductSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable String purchaseCreditsPath();

    @Nullable LocalDate startDate();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable String subscriptionPortalUsageDashboardUrl();

    <R extends @Nullable Object> @Nullable R usersUsage(
            Function<GitLabSubscriptionUsageUsersUsageSelector, R> selection);
}
