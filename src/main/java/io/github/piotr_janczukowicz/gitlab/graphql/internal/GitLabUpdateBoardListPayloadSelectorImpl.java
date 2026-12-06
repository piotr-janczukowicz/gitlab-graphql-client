package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateBoardListPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateBoardListPayloadSelectorImpl implements GitLabUpdateBoardListPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateBoardListPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R list(final Function<GitLabBoardListSelector, R> selection) {
        return cursor.object("list", child -> selection.apply(new GitLabBoardListSelectorImpl(child)));
    }
}
