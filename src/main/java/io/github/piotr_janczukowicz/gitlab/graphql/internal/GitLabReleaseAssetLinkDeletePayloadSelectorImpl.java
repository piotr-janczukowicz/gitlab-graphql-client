package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetLinkDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetLinkSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabReleaseAssetLinkDeletePayloadSelectorImpl implements GitLabReleaseAssetLinkDeletePayloadSelector {

    private final Cursor cursor;

    GitLabReleaseAssetLinkDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R link(final Function<GitLabReleaseAssetLinkSelector, R> selection) {
        return cursor.object("link", child -> selection.apply(new GitLabReleaseAssetLinkSelectorImpl(child)));
    }
}
