package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitDiscoveryCardExperimentContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabOrbitDiscoveryCardExperimentContextSelectorImpl
        implements GitLabOrbitDiscoveryCardExperimentContextSelector {

    private final Cursor cursor;

    GitLabOrbitDiscoveryCardExperimentContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String experiment() {
        return cursor.requiredScalar("experiment", LeafType.STRING);
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public String variant() {
        return cursor.requiredScalar("variant", LeafType.STRING);
    }
}
