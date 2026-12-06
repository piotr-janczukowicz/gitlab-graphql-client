package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdVersionSetCreatePayloadSelectorImpl implements GitLabCdVersionSetCreatePayloadSelector {

    private final Cursor cursor;

    GitLabCdVersionSetCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R versionSet(
            final Function<GitLabCdVersionSetSelector, R> selection) {
        return cursor.object("versionSet", child -> selection.apply(new GitLabCdVersionSetSelectorImpl(child)));
    }
}
