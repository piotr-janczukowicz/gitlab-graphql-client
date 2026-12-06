package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionsStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositionImageDiffNotePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRepositionImageDiffNotePayloadSelectorImpl implements GitLabRepositionImageDiffNotePayloadSelector {

    private final Cursor cursor;

    GitLabRepositionImageDiffNotePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R note(final Function<GitLabNoteSelector, R> selection) {
        return cursor.object("note", child -> selection.apply(new GitLabNoteSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R quickActionsStatus(
            final Function<GitLabQuickActionsStatusSelector, R> selection) {
        return cursor.object(
                "quickActionsStatus", child -> selection.apply(new GitLabQuickActionsStatusSelectorImpl(child)));
    }
}
