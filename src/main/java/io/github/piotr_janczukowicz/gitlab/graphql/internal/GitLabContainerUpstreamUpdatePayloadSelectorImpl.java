package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerUpstreamUpdatePayloadSelectorImpl implements GitLabContainerUpstreamUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabContainerUpstreamUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R upstream(
            final Function<GitLabContainerUpstreamDetailsSelector, R> selection) {
        return cursor.object(
                "upstream", child -> selection.apply(new GitLabContainerUpstreamDetailsSelectorImpl(child)));
    }
}
