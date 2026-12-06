package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelDestroyPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMlModelDestroyPayloadSelectorImpl implements GitLabMlModelDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabMlModelDestroyPayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R model(final Function<GitLabMlModelSelector, R> selection) {
        return cursor.object("model", child -> selection.apply(new GitLabMlModelSelectorImpl(child)));
    }
}
