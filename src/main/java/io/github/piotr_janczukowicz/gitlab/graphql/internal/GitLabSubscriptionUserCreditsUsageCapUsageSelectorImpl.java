package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageCapUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSubscriptionUserCreditsUsageCapUsageSelectorImpl
        implements GitLabSubscriptionUserCreditsUsageCapUsageSelector {

    private final Cursor cursor;

    GitLabSubscriptionUserCreditsUsageCapUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double creditsUsed() {
        return cursor.requiredScalar("creditsUsed", LeafType.FLOAT);
    }

    @Override
    public double limit() {
        return cursor.requiredScalar("limit", LeafType.FLOAT);
    }
}
