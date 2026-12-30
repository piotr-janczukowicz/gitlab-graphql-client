package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiProjectMemorySavePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiProjectMemorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiProjectMemorySavePayloadSelectorImpl implements GitLabAiProjectMemorySavePayloadSelector {

    private final Cursor cursor;

    GitLabAiProjectMemorySavePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R memory(final Function<GitLabAiProjectMemorySelector, R> selection) {
        return cursor.object("memory", child -> selection.apply(new GitLabAiProjectMemorySelectorImpl(child)));
    }
}
