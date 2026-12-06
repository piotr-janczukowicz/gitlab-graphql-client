package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupReleaseStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupStatsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupStatsSelectorImpl implements GitLabGroupStatsSelector {

    private final Cursor cursor;

    GitLabGroupStatsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R releaseStats(
            final Function<GitLabGroupReleaseStatsSelector, R> selection) {
        return cursor.object("releaseStats", child -> selection.apply(new GitLabGroupReleaseStatsSelectorImpl(child)));
    }
}
