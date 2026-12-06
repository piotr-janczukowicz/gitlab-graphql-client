package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestDestroyWorkItemRelationsPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestDestroyWorkItemRelationsPayloadSelectorImpl
        implements GitLabMergeRequestDestroyWorkItemRelationsPayloadSelector {

    private final Cursor cursor;

    GitLabMergeRequestDestroyWorkItemRelationsPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R mergeRequest(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.object("mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public List<String> removedRelationIds() {
        return cursor.scalarList("removedRelationIds", LeafType.STRING);
    }
}
