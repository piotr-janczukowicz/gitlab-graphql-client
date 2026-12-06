package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserAchievementCountSelectorImpl implements GitLabUserAchievementCountSelector {

    private final Cursor cursor;

    GitLabUserAchievementCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R achievement(final Function<GitLabAchievementSelector, R> selection) {
        return cursor.requiredObject("achievement", child -> selection.apply(new GitLabAchievementSelectorImpl(child)));
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public Instant firstAwardedAt() {
        return cursor.requiredScalar("firstAwardedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestUserAchievement(
            final Function<GitLabUserAchievementSelector, R> selection) {
        return cursor.object(
                "latestUserAchievement", child -> selection.apply(new GitLabUserAchievementSelectorImpl(child)));
    }
}
