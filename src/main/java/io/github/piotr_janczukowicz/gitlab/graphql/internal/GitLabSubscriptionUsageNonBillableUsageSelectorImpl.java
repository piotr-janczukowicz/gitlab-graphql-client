package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageNonBillableUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUsageNonBillableUsageSelectorImpl
        implements GitLabSubscriptionUsageNonBillableUsageSelector {

    private final Cursor cursor;

    GitLabSubscriptionUsageNonBillableUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> dailyUsage(
            final Function<GitLabSubscriptionDailyUsageSelector, R> selection) {
        return cursor.requiredList(
                "dailyUsage", child -> selection.apply(new GitLabSubscriptionDailyUsageSelectorImpl(child)));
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
