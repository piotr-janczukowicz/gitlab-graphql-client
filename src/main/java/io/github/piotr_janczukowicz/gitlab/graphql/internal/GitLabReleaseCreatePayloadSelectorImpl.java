package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabReleaseCreatePayloadSelectorImpl implements GitLabReleaseCreatePayloadSelector {

    private final Cursor cursor;

    GitLabReleaseCreatePayloadSelectorImpl(final Cursor cursor) {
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

    @Override
    public List<String> warnings() {
        return cursor.scalarList("warnings", LeafType.STRING);
    }
}
