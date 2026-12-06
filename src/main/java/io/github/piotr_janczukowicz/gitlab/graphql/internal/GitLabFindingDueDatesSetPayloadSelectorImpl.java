package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingDueDatesSetErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingDueDatesSetPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabFindingDueDatesSetPayloadSelectorImpl implements GitLabFindingDueDatesSetPayloadSelector {

    private final Cursor cursor;

    GitLabFindingDueDatesSetPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer assigned() {
        return cursor.scalar("assigned", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> errors(
            final Function<GitLabFindingDueDatesSetErrorSelector, R> selection) {
        return cursor.requiredList(
                "errors", child -> selection.apply(new GitLabFindingDueDatesSetErrorSelectorImpl(child)));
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
