package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageApplicableCapsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageCapUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUserCreditsUsageApplicableCapsSelectorImpl
        implements GitLabSubscriptionUserCreditsUsageApplicableCapsSelector {

    private final Cursor cursor;

    GitLabSubscriptionUserCreditsUsageApplicableCapsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R daily(
            final Function<GitLabSubscriptionUserCreditsUsageCapUsageSelector, R> selection) {
        return cursor.object(
                "daily", child -> selection.apply(new GitLabSubscriptionUserCreditsUsageCapUsageSelectorImpl(child)));
    }
}
