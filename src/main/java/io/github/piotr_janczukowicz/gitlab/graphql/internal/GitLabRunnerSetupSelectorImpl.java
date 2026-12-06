package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerSetupSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabRunnerSetupSelectorImpl implements GitLabRunnerSetupSelector {

    private final Cursor cursor;

    GitLabRunnerSetupSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String installInstructions() {
        return cursor.requiredScalar("installInstructions", LeafType.STRING);
    }

    @Override
    public @Nullable String registerInstructions() {
        return cursor.scalar("registerInstructions", LeafType.STRING);
    }
}
