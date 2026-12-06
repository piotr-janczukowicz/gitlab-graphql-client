package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSavedViewCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSavedViewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestSavedViewCreatePayloadSelectorImpl
        implements GitLabMergeRequestSavedViewCreatePayloadSelector {

    private final Cursor cursor;

    GitLabMergeRequestSavedViewCreatePayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabMergeRequestSavedViewSelector, R> selection) {
        return cursor.object("savedView", child -> selection.apply(new GitLabMergeRequestSavedViewSelectorImpl(child)));
    }
}
