package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerUpstreamCreatePayloadSelectorImpl implements GitLabContainerUpstreamCreatePayloadSelector {

    private final Cursor cursor;

    GitLabContainerUpstreamCreatePayloadSelectorImpl(final Cursor cursor) {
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
