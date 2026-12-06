package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecondarySecurityFeatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSecondarySecurityFeatureSelectorImpl implements GitLabSecondarySecurityFeatureSelector {

    private final Cursor cursor;

    GitLabSecondarySecurityFeatureSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String configurationText() {
        return cursor.requiredScalar("configurationText", LeafType.STRING);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }
}
