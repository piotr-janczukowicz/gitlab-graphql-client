package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageNonBillableUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUserCreditsUsageNonBillableUsageSelectorImpl
        implements GitLabSubscriptionUserCreditsUsageNonBillableUsageSelector {

    private final Cursor cursor;

    GitLabSubscriptionUserCreditsUsageNonBillableUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> dailyUsage(
            final Function<GitLabSubscriptionUserCreditsUsageDailyUsageSelector, R> selection) {
        return cursor.requiredList(
                "dailyUsage",
                child -> selection.apply(new GitLabSubscriptionUserCreditsUsageDailyUsageSelectorImpl(child)));
    }

    @Override
    public String productId() {
        return cursor.requiredScalar("productId", LeafType.STRING);
    }

    @Override
    public @Nullable String skipReason() {
        return cursor.scalar("skipReason", LeafType.STRING);
    }

    @Override
    public double totalCreditsUsed() {
        return cursor.requiredScalar("totalCreditsUsed", LeafType.FLOAT);
    }
}
