package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabReleaseDeletePayloadSelectorImpl implements GitLabReleaseDeletePayloadSelector {

    private final Cursor cursor;

    GitLabReleaseDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R release(final Function<GitLabReleaseSelector, R> selection) {
        return cursor.object("release", child -> selection.apply(new GitLabReleaseSelectorImpl(child)));
    }
}
