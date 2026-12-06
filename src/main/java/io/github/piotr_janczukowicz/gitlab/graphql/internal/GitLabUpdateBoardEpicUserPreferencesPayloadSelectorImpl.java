package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicUserPreferencesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateBoardEpicUserPreferencesPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabUpdateBoardEpicUserPreferencesPayloadSelectorImpl
        implements GitLabUpdateBoardEpicUserPreferencesPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateBoardEpicUserPreferencesPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R epicUserPreferences(
            final Function<GitLabBoardEpicUserPreferencesSelector, R> selection) {
        return cursor.object(
                "epicUserPreferences", child -> selection.apply(new GitLabBoardEpicUserPreferencesSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
