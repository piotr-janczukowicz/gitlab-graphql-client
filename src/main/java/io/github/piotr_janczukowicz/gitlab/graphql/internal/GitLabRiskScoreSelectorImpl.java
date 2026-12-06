package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskFactorsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskRating;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskScoreByProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskScoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRiskScoreSelectorImpl implements GitLabRiskScoreSelector {

    private final Cursor cursor;

    GitLabRiskScoreSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> byProject(
            final Paging paging, final Function<GitLabRiskScoreByProjectSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "byProject",
                child -> selection.apply(new GitLabRiskScoreByProjectSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R factors(final Function<GitLabRiskFactorsSelector, R> selection) {
        return cursor.object("factors", child -> selection.apply(new GitLabRiskFactorsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer projectCount() {
        return cursor.scalar("projectCount", LeafType.INT);
    }

    @Override
    public GitLabRiskRating rating() {
        return cursor.requiredScalar("rating", LeafType.ofEnum(GitLabRiskRating::of, GitLabRiskRating.LOW));
    }

    @Override
    public double score() {
        return cursor.requiredScalar("score", LeafType.FLOAT);
    }
}
