package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMavenUpstreamUpdatePayloadSelectorImpl implements GitLabMavenUpstreamUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabMavenUpstreamUpdatePayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabMavenUpstreamDetailsSelector, R> selection) {
        return cursor.object("upstream", child -> selection.apply(new GitLabMavenUpstreamDetailsSelectorImpl(child)));
    }
}
