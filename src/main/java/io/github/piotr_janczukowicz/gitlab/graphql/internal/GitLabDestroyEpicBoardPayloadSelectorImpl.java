package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDestroyEpicBoardPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicBoardSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabDestroyEpicBoardPayloadSelectorImpl implements GitLabDestroyEpicBoardPayloadSelector {

    private final Cursor cursor;

    GitLabDestroyEpicBoardPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R epicBoard(final Function<GitLabEpicBoardSelector, R> selection) {
        return cursor.object("epicBoard", child -> selection.apply(new GitLabEpicBoardSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
