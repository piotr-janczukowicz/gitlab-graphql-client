package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicBoardListDestroyPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabEpicBoardListDestroyPayloadSelectorImpl implements GitLabEpicBoardListDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabEpicBoardListDestroyPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R list(final Function<GitLabEpicListSelector, R> selection) {
        return cursor.object("list", child -> selection.apply(new GitLabEpicListSelectorImpl(child)));
    }
}
