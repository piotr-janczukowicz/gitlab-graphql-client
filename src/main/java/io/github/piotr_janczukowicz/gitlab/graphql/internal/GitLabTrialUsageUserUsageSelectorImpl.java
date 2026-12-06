package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsageUserUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabTrialUsageUserUsageSelectorImpl implements GitLabTrialUsageUserUsageSelector {

    private final Cursor cursor;

    GitLabTrialUsageUserUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double totalCredits() {
        return cursor.scalar("totalCredits", LeafType.FLOAT);
    }
}
