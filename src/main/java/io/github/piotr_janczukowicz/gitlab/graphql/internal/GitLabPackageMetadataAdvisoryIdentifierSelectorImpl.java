package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisoryIdentifierSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPackageMetadataAdvisoryIdentifierSelectorImpl
        implements GitLabPackageMetadataAdvisoryIdentifierSelector {

    private final Cursor cursor;

    GitLabPackageMetadataAdvisoryIdentifierSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }

    @Override
    public String value() {
        return cursor.requiredScalar("value", LeafType.STRING);
    }
}
