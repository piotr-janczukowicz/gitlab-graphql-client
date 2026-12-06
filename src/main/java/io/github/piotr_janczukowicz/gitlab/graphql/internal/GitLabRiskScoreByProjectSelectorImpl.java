package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskRating;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskScoreByProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRiskScoreByProjectSelectorImpl implements GitLabRiskScoreByProjectSelector {

    private final Cursor cursor;

    GitLabRiskScoreByProjectSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabRiskRating rating() {
        return cursor.scalar("rating", LeafType.ofEnum(GitLabRiskRating::of, GitLabRiskRating.LOW));
    }

    @Override
    public @Nullable Double score() {
        return cursor.scalar("score", LeafType.FLOAT);
    }
}
