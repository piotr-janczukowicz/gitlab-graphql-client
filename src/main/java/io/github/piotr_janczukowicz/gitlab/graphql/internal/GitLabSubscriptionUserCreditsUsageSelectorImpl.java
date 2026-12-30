package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageFlowTypeInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageApplicableCapsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageNonBillableUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageProductSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUserCreditsUsageSelectorImpl implements GitLabSubscriptionUserCreditsUsageSelector {

    private final Cursor cursor;

    GitLabSubscriptionUserCreditsUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R applicableCaps(
            final Function<GitLabSubscriptionUserCreditsUsageApplicableCapsSelector, R> selection) {
        return cursor.object(
                "applicableCaps",
                child -> selection.apply(new GitLabSubscriptionUserCreditsUsageApplicableCapsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R blockedStatus(
            final Function<GitLabSubscriptionUsageBlockedStatusSelector, R> selection) {
        return cursor.object(
                "blockedStatus", child -> selection.apply(new GitLabSubscriptionUsageBlockedStatusSelectorImpl(child)));
    }

    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> List<R> dailyUsage(
            final Function<GitLabSubscriptionUserCreditsUsageDailyUsageSelector, R> selection) {
        return cursor.list(
                "dailyUsage",
                child -> selection.apply(new GitLabSubscriptionUserCreditsUsageDailyUsageSelectorImpl(child)));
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

    @Override
    public @Nullable Instant lastEventTransactionAt() {
        return cursor.scalar("lastEventTransactionAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> nonBillableUsage(
            final Function<GitLabSubscriptionUserCreditsUsageNonBillableUsageSelector, R> selection) {
        return cursor.list(
                "nonBillableUsage",
                child -> selection.apply(new GitLabSubscriptionUserCreditsUsageNonBillableUsageSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> products(
            final Function<GitLabSubscriptionUserCreditsUsageProductSelector, R> selection) {
        return cursor.list(
                "products", child -> selection.apply(new GitLabSubscriptionUserCreditsUsageProductSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate startDate() {
        return cursor.scalar("startDate", LeafType.LOCAL_DATE);
    }

    @Deprecated(since = "19.6")
    @Override
    public <R extends @Nullable Object> List<R> usedFlowTypes(
            final Function<GitLabSubscriptionUsageFlowTypeInfoSelector, R> selection) {
        return cursor.list(
                "usedFlowTypes", child -> selection.apply(new GitLabSubscriptionUsageFlowTypeInfoSelectorImpl(child)));
    }
}
