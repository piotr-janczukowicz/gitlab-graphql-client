package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabActiveTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsersUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTrialUsageSelectorImpl implements GitLabTrialUsageSelector {

    private final Cursor cursor;

    GitLabTrialUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R activeTrial(
            final Function<GitLabActiveTrialSelector, R> selection) {
        return cursor.object("activeTrial", child -> selection.apply(new GitLabActiveTrialSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R usersUsage(
            final Function<GitLabTrialUsersUsageSelector, R> selection) {
        return cursor.object("usersUsage", child -> selection.apply(new GitLabTrialUsersUsageSelectorImpl(child)));
    }
}
