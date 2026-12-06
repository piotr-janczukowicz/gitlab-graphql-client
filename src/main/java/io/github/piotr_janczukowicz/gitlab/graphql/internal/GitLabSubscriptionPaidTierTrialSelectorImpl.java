package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionPaidTierTrialSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionPaidTierTrialSelectorImpl implements GitLabSubscriptionPaidTierTrialSelector {

    private final Cursor cursor;

    GitLabSubscriptionPaidTierTrialSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> dailyUsage(
            final Function<GitLabSubscriptionDailyUsageSelector, R> selection) {
        return cursor.list("dailyUsage", child -> selection.apply(new GitLabSubscriptionDailyUsageSelectorImpl(child)));
    }

    @Override
    public boolean isActive() {
        return cursor.requiredScalar("isActive", LeafType.BOOLEAN);
    }
}
