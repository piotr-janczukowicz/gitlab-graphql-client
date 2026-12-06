package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerArchitectureSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

@Deprecated
final class GitLabRunnerArchitectureSelectorImpl implements GitLabRunnerArchitectureSelector {

    private final Cursor cursor;

    GitLabRunnerArchitectureSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String downloadLocation() {
        return cursor.requiredScalar("downloadLocation", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
