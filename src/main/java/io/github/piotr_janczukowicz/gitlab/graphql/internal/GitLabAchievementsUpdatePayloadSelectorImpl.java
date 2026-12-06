package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementsUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAchievementsUpdatePayloadSelectorImpl implements GitLabAchievementsUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAchievementsUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R achievement(
            final Function<GitLabAchievementSelector, R> selection) {
        return cursor.object("achievement", child -> selection.apply(new GitLabAchievementSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
