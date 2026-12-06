package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCveEnrichmentTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabCveEnrichmentTypeSelectorImpl implements GitLabCveEnrichmentTypeSelector {

    private final Cursor cursor;

    GitLabCveEnrichmentTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String cve() {
        return cursor.requiredScalar("cve", LeafType.STRING);
    }

    @Override
    public double epssScore() {
        return cursor.requiredScalar("epssScore", LeafType.FLOAT);
    }

    @Override
    public boolean isKnownExploit() {
        return cursor.requiredScalar("isKnownExploit", LeafType.BOOLEAN);
    }
}
