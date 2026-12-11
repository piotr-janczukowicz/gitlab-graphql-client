package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamTestConnectionPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralUpstreamTestConnectionPayloadSelectorImpl
        implements GitLabArtifactCentralUpstreamTestConnectionPayloadSelector {

    private final Cursor cursor;

    GitLabArtifactCentralUpstreamTestConnectionPayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable Integer httpStatus() {
        return cursor.scalar("httpStatus", LeafType.INT);
    }

    @Override
    public @Nullable Boolean passed() {
        return cursor.scalar("passed", LeafType.BOOLEAN);
    }
}
