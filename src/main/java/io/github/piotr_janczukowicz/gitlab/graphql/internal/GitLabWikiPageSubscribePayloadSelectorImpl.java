package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageSubscribePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWikiPageSubscribePayloadSelectorImpl implements GitLabWikiPageSubscribePayloadSelector {

    private final Cursor cursor;

    GitLabWikiPageSubscribePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R wikiPage(final Function<GitLabWikiPageSelector, R> selection) {
        return cursor.object("wikiPage", child -> selection.apply(new GitLabWikiPageSelectorImpl(child)));
    }
}
