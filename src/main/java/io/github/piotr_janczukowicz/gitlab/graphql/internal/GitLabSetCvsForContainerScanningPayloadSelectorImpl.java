package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSetCvsForContainerScanningPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSetCvsForContainerScanningPayloadSelectorImpl
        implements GitLabSetCvsForContainerScanningPayloadSelector {

    private final Cursor cursor;

    GitLabSetCvsForContainerScanningPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean cvsForContainerScanningEnabled() {
        return cursor.scalar("cvsForContainerScanningEnabled", LeafType.BOOLEAN);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
