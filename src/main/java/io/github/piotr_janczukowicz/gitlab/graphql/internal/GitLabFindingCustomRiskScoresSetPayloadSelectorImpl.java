package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingCustomRiskScoresSetErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingCustomRiskScoresSetPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabFindingCustomRiskScoresSetPayloadSelectorImpl
        implements GitLabFindingCustomRiskScoresSetPayloadSelector {

    private final Cursor cursor;

    GitLabFindingCustomRiskScoresSetPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer assigned() {
        return cursor.scalar("assigned", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> errors(
            final Function<GitLabFindingCustomRiskScoresSetErrorSelector, R> selection) {
        return cursor.requiredList(
                "errors", child -> selection.apply(new GitLabFindingCustomRiskScoresSetErrorSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer removed() {
        return cursor.scalar("removed", LeafType.INT);
    }

    @Override
    public @Nullable Integer skipped() {
        return cursor.scalar("skipped", LeafType.INT);
    }
}
