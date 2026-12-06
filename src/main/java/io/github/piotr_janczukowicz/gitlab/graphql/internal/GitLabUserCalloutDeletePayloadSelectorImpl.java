package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserCalloutDeletePayloadSelectorImpl implements GitLabUserCalloutDeletePayloadSelector {

    private final Cursor cursor;

    GitLabUserCalloutDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R userCallout(
            final Function<GitLabUserCalloutSelector, R> selection) {
        return cursor.object("userCallout", child -> selection.apply(new GitLabUserCalloutSelectorImpl(child)));
    }
}
