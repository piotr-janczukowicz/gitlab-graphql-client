package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSetContainerScanningForRegistryPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSetContainerScanningForRegistryPayloadSelectorImpl
        implements GitLabSetContainerScanningForRegistryPayloadSelector {

    private final Cursor cursor;

    GitLabSetContainerScanningForRegistryPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean containerScanningForRegistryEnabled() {
        return cursor.scalar("containerScanningForRegistryEnabled", LeafType.BOOLEAN);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
