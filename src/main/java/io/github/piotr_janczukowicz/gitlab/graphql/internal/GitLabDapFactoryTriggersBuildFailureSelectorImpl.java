package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryTriggersBuildFailureSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDapFactoryTriggersBuildFailureSelectorImpl implements GitLabDapFactoryTriggersBuildFailureSelector {

    private final Cursor cursor;

    GitLabDapFactoryTriggersBuildFailureSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public @Nullable String stage() {
        return cursor.scalar("stage", LeafType.STRING);
    }

    @Override
    public boolean triggerPaused() {
        return cursor.requiredScalar("triggerPaused", LeafType.BOOLEAN);
    }
}
