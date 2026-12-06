package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneStatsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMilestoneStatsSelectorImpl implements GitLabMilestoneStatsSelector {

    private final Cursor cursor;

    GitLabMilestoneStatsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer closedIssuesCount() {
        return cursor.scalar("closedIssuesCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalIssuesCount() {
        return cursor.scalar("totalIssuesCount", LeafType.INT);
    }
}
