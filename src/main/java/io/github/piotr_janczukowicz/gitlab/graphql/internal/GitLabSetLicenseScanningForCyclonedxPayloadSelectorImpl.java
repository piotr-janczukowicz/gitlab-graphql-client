package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSetLicenseScanningForCyclonedxPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSetLicenseScanningForCyclonedxPayloadSelectorImpl
        implements GitLabSetLicenseScanningForCyclonedxPayloadSelector {

    private final Cursor cursor;

    GitLabSetLicenseScanningForCyclonedxPayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable Boolean licenseScanningForCyclonedxEnabled() {
        return cursor.scalar("licenseScanningForCyclonedxEnabled", LeafType.BOOLEAN);
    }
}
