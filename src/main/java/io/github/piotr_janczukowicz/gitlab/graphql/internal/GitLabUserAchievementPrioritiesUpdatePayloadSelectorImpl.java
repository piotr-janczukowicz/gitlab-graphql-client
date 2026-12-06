package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementPrioritiesUpdatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserAchievementPrioritiesUpdatePayloadSelectorImpl
        implements GitLabUserAchievementPrioritiesUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabUserAchievementPrioritiesUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> userAchievements(
            final Function<GitLabUserAchievementSelector, R> selection) {
        return cursor.requiredList(
                "userAchievements", child -> selection.apply(new GitLabUserAchievementSelectorImpl(child)));
    }
}
