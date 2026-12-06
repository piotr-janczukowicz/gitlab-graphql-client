package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestCreateWorkItemRelationsPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemRelationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestCreateWorkItemRelationsPayloadSelectorImpl
        implements GitLabMergeRequestCreateWorkItemRelationsPayloadSelector {

    private final Cursor cursor;

    GitLabMergeRequestCreateWorkItemRelationsPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> workItemRelations(
            final Function<GitLabMergeRequestWorkItemRelationSelector, R> selection) {
        return cursor.list(
                "workItemRelations",
                child -> selection.apply(new GitLabMergeRequestWorkItemRelationSelectorImpl(child)));
    }
}
