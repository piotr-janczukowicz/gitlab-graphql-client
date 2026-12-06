package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsageUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsageUserUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTrialUsageUserSelectorImpl implements GitLabTrialUsageUserSelector {

    private final Cursor cursor;

    GitLabTrialUsageUserSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String avatarUrl() {
        return cursor.scalar("avatarUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R usage(
            final Function<GitLabTrialUsageUserUsageSelector, R> selection) {
        return cursor.object("usage", child -> selection.apply(new GitLabTrialUsageUserUsageSelectorImpl(child)));
    }

    @Override
    public String username() {
        return cursor.requiredScalar("username", LeafType.STRING);
    }
}
