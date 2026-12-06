package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutGateResolvePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutTransitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdRolloutGateResolvePayloadSelectorImpl implements GitLabCdRolloutGateResolvePayloadSelector {

    private final Cursor cursor;

    GitLabCdRolloutGateResolvePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R rolloutTransition(
            final Function<GitLabCdRolloutTransitionSelector, R> selection) {
        return cursor.object(
                "rolloutTransition", child -> selection.apply(new GitLabCdRolloutTransitionSelectorImpl(child)));
    }
}
