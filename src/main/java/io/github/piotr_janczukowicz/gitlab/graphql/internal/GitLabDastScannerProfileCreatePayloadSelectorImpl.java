package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScannerProfileCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScannerProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDastScannerProfileCreatePayloadSelectorImpl implements GitLabDastScannerProfileCreatePayloadSelector {

    private final Cursor cursor;

    GitLabDastScannerProfileCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dastScannerProfile(
            final Function<GitLabDastScannerProfileSelector, R> selection) {
        return cursor.object(
                "dastScannerProfile", child -> selection.apply(new GitLabDastScannerProfileSelectorImpl(child)));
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
