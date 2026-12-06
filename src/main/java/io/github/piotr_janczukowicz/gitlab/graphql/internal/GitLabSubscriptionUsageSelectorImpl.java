package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDailyUsageSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionMonthlyCommitmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionMonthlyWaiverSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionOverageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionPaidTierTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageDailyUsageFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageDailyUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageNonBillableUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageProductSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUsersUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUsageSelectorImpl implements GitLabSubscriptionUsageSelector {

    private final Cursor cursor;

    GitLabSubscriptionUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R budgetCaps(
            final Function<GitLabSubscriptionBudgetCapsSelector, R> selection) {
        return cursor.object(
                "budgetCaps", child -> selection.apply(new GitLabSubscriptionBudgetCapsSelectorImpl(child)));
    }

    @Deprecated(since = "19.6")
    @Override
    public boolean canAcceptOverageTerms() {
        return cursor.requiredScalar("canAcceptOverageTerms", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Double dailyAverage() {
        return cursor.scalar("dailyAverage", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> List<R> dailyUsage(
            final GitLabSubscriptionUsageDailyUsageFilter filter,
            final Function<GitLabSubscriptionDailyUsageSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.list(
                "dailyUsage",
                child -> selection.apply(new GitLabSubscriptionDailyUsageSelectorImpl(child)),
                Argument.of("limit", "Int", filter.limit()),
                Argument.of("sort", "DailyUsageSort", filter.sort(), GitLabDailyUsageSort::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> dailyUsage(
            final Function<GitLabSubscriptionDailyUsageSelector, R> selection) {
        return dailyUsage(
                GitLabSubscriptionUsageDailyUsageFilterBuilder.builder().build(), selection);
    }

    @Deprecated(since = "19.6")
    @Override
    public boolean dapPromoEnabled() {
        return cursor.requiredScalar("dapPromoEnabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable LocalDate endDate() {
        return cursor.scalar("endDate", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable Boolean isOutdatedClient() {
        return cursor.scalar("isOutdatedClient", LeafType.BOOLEAN);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Instant lastEventTransactionAt() {
        return cursor.scalar("lastEventTransactionAt", LeafType.INSTANT);
    }

    @Deprecated(since = "19.6")
    @Override
    public <R extends @Nullable Object> @Nullable R monthlyCommitment(
            final Function<GitLabSubscriptionMonthlyCommitmentSelector, R> selection) {
        return cursor.object(
                "monthlyCommitment",
                child -> selection.apply(new GitLabSubscriptionMonthlyCommitmentSelectorImpl(child)));
    }

    @Deprecated(since = "19.6")
    @Override
    public <R extends @Nullable Object> @Nullable R monthlyWaiver(
            final Function<GitLabSubscriptionMonthlyWaiverSelector, R> selection) {
        return cursor.object(
                "monthlyWaiver", child -> selection.apply(new GitLabSubscriptionMonthlyWaiverSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> nonBillableUsage(
            final Function<GitLabSubscriptionUsageNonBillableUsageSelector, R> selection) {
        return cursor.list(
                "nonBillableUsage",
                child -> selection.apply(new GitLabSubscriptionUsageNonBillableUsageSelectorImpl(child)));
    }

    @Deprecated(since = "19.6")
    @Override
    public <R extends @Nullable Object> @Nullable R overage(
            final Function<GitLabSubscriptionOverageSelector, R> selection) {
        return cursor.object("overage", child -> selection.apply(new GitLabSubscriptionOverageSelectorImpl(child)));
    }

    @Deprecated(since = "19.6")
    @Override
    public boolean overageTermsAccepted() {
        return cursor.requiredScalar("overageTermsAccepted", LeafType.BOOLEAN);
    }

    @Deprecated(since = "19.6")
    @Override
    public <R extends @Nullable Object> R paidTierTrial(
            final Function<GitLabSubscriptionPaidTierTrialSelector, R> selection) {
        return cursor.requiredObject(
                "paidTierTrial", child -> selection.apply(new GitLabSubscriptionPaidTierTrialSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> products(
            final Function<GitLabSubscriptionUsageProductSelector, R> selection) {
        return cursor.list("products", child -> selection.apply(new GitLabSubscriptionUsageProductSelectorImpl(child)));
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable String purchaseCreditsPath() {
        return cursor.scalar("purchaseCreditsPath", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate startDate() {
        return cursor.scalar("startDate", LeafType.LOCAL_DATE);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable String subscriptionPortalUsageDashboardUrl() {
        return cursor.scalar("subscriptionPortalUsageDashboardUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R usersUsage(
            final Function<GitLabSubscriptionUsageUsersUsageSelector, R> selection) {
        return cursor.object(
                "usersUsage", child -> selection.apply(new GitLabSubscriptionUsageUsersUsageSelectorImpl(child)));
    }
}
