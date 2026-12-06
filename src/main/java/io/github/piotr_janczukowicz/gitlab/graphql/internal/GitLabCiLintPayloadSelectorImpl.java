package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigV2Selector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiLintPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiLintPayloadSelectorImpl implements GitLabCiLintPayloadSelector {

    private final Cursor cursor;

    GitLabCiLintPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R config(final Function<GitLabCiConfigV2Selector, R> selection) {
        return cursor.object("config", child -> selection.apply(new GitLabCiConfigV2SelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
