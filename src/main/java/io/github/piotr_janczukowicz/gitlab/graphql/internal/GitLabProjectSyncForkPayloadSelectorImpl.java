package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabForkDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSyncForkPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSyncForkPayloadSelectorImpl implements GitLabProjectSyncForkPayloadSelector {

    private final Cursor cursor;

    GitLabProjectSyncForkPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R details(final Function<GitLabForkDetailsSelector, R> selection) {
        return cursor.object("details", child -> selection.apply(new GitLabForkDetailsSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
