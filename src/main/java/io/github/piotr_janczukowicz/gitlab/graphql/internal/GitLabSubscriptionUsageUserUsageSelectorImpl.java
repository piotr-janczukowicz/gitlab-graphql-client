package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUsageUserUsageSelectorImpl implements GitLabSubscriptionUsageUserUsageSelector {

    private final Cursor cursor;

    GitLabSubscriptionUsageUserUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Double monthlyCommitmentCreditsUsed() {
        return cursor.scalar("monthlyCommitmentCreditsUsed", LeafType.FLOAT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Double monthlyWaiverCreditsUsed() {
        return cursor.scalar("monthlyWaiverCreditsUsed", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double nonBillableCreditsUsed() {
        return cursor.scalar("nonBillableCreditsUsed", LeafType.FLOAT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Double overageCreditsUsed() {
        return cursor.scalar("overageCreditsUsed", LeafType.FLOAT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Double paidTierTrialCreditsUsed() {
        return cursor.scalar("paidTierTrialCreditsUsed", LeafType.FLOAT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable Double totalCredits() {
        return cursor.scalar("totalCredits", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double totalCreditsUsed() {
        return cursor.scalar("totalCreditsUsed", LeafType.FLOAT);
    }
}
