package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicensedFeatureAvailabilitySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabLicensedFeatureAvailabilitySelectorImpl implements GitLabLicensedFeatureAvailabilitySelector {

    private final Cursor cursor;

    GitLabLicensedFeatureAvailabilitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean available() {
        return cursor.requiredScalar("available", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String requiredPlan() {
        return cursor.scalar("requiredPlan", LeafType.STRING);
    }
}
