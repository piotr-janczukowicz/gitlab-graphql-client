package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSavedViewTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSavedViewUnsubscribePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemSavedViewUnsubscribePayloadSelectorImpl
        implements GitLabWorkItemSavedViewUnsubscribePayloadSelector {

    private final Cursor cursor;

    GitLabWorkItemSavedViewUnsubscribePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R savedView(
            final Function<GitLabWorkItemSavedViewTypeSelector, R> selection) {
        return cursor.object("savedView", child -> selection.apply(new GitLabWorkItemSavedViewTypeSelectorImpl(child)));
    }
}
