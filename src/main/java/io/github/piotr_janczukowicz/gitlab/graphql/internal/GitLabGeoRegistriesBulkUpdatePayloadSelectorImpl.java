package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistriesBulkUpdatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryClass;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabGeoRegistriesBulkUpdatePayloadSelectorImpl implements GitLabGeoRegistriesBulkUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabGeoRegistriesBulkUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable GitLabGeoRegistryClass registryClass() {
        return cursor.scalar(
                "registryClass",
                LeafType.ofEnum(GitLabGeoRegistryClass::of, GitLabGeoRegistryClass.ABUSE_REPORT_UPLOAD_REGISTRY));
    }
}
