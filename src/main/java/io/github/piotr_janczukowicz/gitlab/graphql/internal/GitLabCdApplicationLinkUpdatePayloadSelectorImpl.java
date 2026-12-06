package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdApplicationLinkUpdatePayloadSelectorImpl implements GitLabCdApplicationLinkUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabCdApplicationLinkUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R applicationLink(
            final Function<GitLabCdApplicationLinkSelector, R> selection) {
        return cursor.object(
                "applicationLink", child -> selection.apply(new GitLabCdApplicationLinkSelectorImpl(child)));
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
