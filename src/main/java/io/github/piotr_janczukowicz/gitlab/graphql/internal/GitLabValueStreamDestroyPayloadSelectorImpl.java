package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamDestroyPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamDestroyPayloadSelectorImpl implements GitLabValueStreamDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabValueStreamDestroyPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R valueStream(
            final Function<GitLabValueStreamSelector, R> selection) {
        return cursor.object("valueStream", child -> selection.apply(new GitLabValueStreamSelectorImpl(child)));
    }
}
