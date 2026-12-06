package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDastSiteProfileCreatePayloadSelectorImpl implements GitLabDastSiteProfileCreatePayloadSelector {

    private final Cursor cursor;

    GitLabDastSiteProfileCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dastSiteProfile(
            final Function<GitLabDastSiteProfileSelector, R> selection) {
        return cursor.object("dastSiteProfile", child -> selection.apply(new GitLabDastSiteProfileSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Deprecated(since = "14.10")
    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }
}
