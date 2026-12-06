package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAddClosingMergeRequestPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemClosingMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemAddClosingMergeRequestPayloadSelectorImpl
        implements GitLabWorkItemAddClosingMergeRequestPayloadSelector {

    private final Cursor cursor;

    GitLabWorkItemAddClosingMergeRequestPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R closingMergeRequest(
            final Function<GitLabWorkItemClosingMergeRequestSelector, R> selection) {
        return cursor.object(
                "closingMergeRequest",
                child -> selection.apply(new GitLabWorkItemClosingMergeRequestSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("workItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }
}
