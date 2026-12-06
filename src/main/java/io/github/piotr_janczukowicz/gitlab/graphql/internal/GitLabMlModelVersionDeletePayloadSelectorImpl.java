package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMlModelVersionDeletePayloadSelectorImpl implements GitLabMlModelVersionDeletePayloadSelector {

    private final Cursor cursor;

    GitLabMlModelVersionDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R modelVersion(
            final Function<GitLabMlModelVersionSelector, R> selection) {
        return cursor.object("modelVersion", child -> selection.apply(new GitLabMlModelVersionSelectorImpl(child)));
    }
}
