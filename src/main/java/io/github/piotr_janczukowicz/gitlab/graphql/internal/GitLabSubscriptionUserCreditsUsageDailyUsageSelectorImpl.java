package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageDailyUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;

final class GitLabSubscriptionUserCreditsUsageDailyUsageSelectorImpl
        implements GitLabSubscriptionUserCreditsUsageDailyUsageSelector {

    private final Cursor cursor;

    GitLabSubscriptionUserCreditsUsageDailyUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double creditsUsed() {
        return cursor.requiredScalar("creditsUsed", LeafType.FLOAT);
    }

    @Override
    public LocalDate date() {
        return cursor.requiredScalar("date", LeafType.LOCAL_DATE);
    }
}
