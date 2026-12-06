package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedCapType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUsageBlockedStatusSelectorImpl implements GitLabSubscriptionUsageBlockedStatusSelector {

    private final Cursor cursor;

    GitLabSubscriptionUsageBlockedStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean blocked() {
        return cursor.requiredScalar("blocked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabSubscriptionUsageBlockedCapType capType() {
        return cursor.scalar(
                "capType",
                LeafType.ofEnum(
                        GitLabSubscriptionUsageBlockedCapType::of,
                        GitLabSubscriptionUsageBlockedCapType.FLAT_USER_CAP));
    }
}
