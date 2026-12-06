package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateBoardPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateBoardPayloadSelectorImpl implements GitLabUpdateBoardPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateBoardPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R board(final Function<GitLabBoardSelector, R> selection) {
        return cursor.object("board", child -> selection.apply(new GitLabBoardSelectorImpl(child)));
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
