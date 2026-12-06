package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionMonthlyCommitmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionMonthlyCommitmentSelectorImpl implements GitLabSubscriptionMonthlyCommitmentSelector {

    private final Cursor cursor;

    GitLabSubscriptionMonthlyCommitmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> List<R> dailyUsage(
            final Function<GitLabSubscriptionDailyUsageSelector, R> selection) {
        return cursor.list("dailyUsage", child -> selection.apply(new GitLabSubscriptionDailyUsageSelectorImpl(child)));
    }

    @Override
    public @Nullable Double totalCredits() {
        return cursor.scalar("totalCredits", LeafType.FLOAT);
    }
}
