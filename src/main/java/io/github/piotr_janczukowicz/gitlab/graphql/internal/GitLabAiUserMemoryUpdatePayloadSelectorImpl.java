package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUserMemorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUserMemoryUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiUserMemoryUpdatePayloadSelectorImpl implements GitLabAiUserMemoryUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAiUserMemoryUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean conflict() {
        return cursor.scalar("conflict", LeafType.BOOLEAN);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R userMemory(
            final Function<GitLabAiUserMemorySelector, R> selection) {
        return cursor.object("userMemory", child -> selection.apply(new GitLabAiUserMemorySelectorImpl(child)));
    }
}
