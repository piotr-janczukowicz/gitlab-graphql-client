package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelBoundaryUpdatePayloadSelectorImpl implements GitLabAiModelBoundaryUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAiModelBoundaryUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R boundary(
            final Function<GitLabAiModelBoundarySelector, R> selection) {
        return cursor.object("boundary", child -> selection.apply(new GitLabAiModelBoundarySelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
