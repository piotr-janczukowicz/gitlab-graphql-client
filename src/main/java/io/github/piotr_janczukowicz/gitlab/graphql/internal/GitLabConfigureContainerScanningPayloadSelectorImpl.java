package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConfigureContainerScanningPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabConfigureContainerScanningPayloadSelectorImpl
        implements GitLabConfigureContainerScanningPayloadSelector {

    private final Cursor cursor;

    GitLabConfigureContainerScanningPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String branch() {
        return cursor.scalar("branch", LeafType.STRING);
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
    public @Nullable String successPath() {
        return cursor.scalar("successPath", LeafType.STRING);
    }
}
