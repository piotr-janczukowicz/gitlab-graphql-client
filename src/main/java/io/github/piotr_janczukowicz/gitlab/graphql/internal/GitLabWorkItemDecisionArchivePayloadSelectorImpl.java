package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionArchivePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDecisionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemDecisionArchivePayloadSelectorImpl implements GitLabWorkItemDecisionArchivePayloadSelector {

    private final Cursor cursor;

    GitLabWorkItemDecisionArchivePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R decision(
            final Function<GitLabWorkItemDecisionSelector, R> selection) {
        return cursor.object("decision", child -> selection.apply(new GitLabWorkItemDecisionSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
