package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryDestroyPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityCategoryDestroyPayloadSelectorImpl implements GitLabSecurityCategoryDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabSecurityCategoryDestroyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> deletedAttributesGid() {
        return cursor.scalarList("deletedAttributesGid", LeafType.STRING);
    }

    @Override
    public @Nullable String deletedCategoryGid() {
        return cursor.scalar("deletedCategoryGid", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
