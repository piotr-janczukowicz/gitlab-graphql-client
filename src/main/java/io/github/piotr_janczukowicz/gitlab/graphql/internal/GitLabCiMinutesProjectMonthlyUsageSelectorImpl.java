package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiMinutesProjectMonthlyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiMinutesProjectMonthlyUsageSelectorImpl implements GitLabCiMinutesProjectMonthlyUsageSelector {

    private final Cursor cursor;

    GitLabCiMinutesProjectMonthlyUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer minutes() {
        return cursor.scalar("minutes", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer sharedRunnersDuration() {
        return cursor.scalar("sharedRunnersDuration", LeafType.INT);
    }
}
