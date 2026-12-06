package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdApplicationCreatePayloadSelectorImpl implements GitLabCdApplicationCreatePayloadSelector {

    private final Cursor cursor;

    GitLabCdApplicationCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R application(
            final Function<GitLabCdApplicationSelector, R> selection) {
        return cursor.object("application", child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
