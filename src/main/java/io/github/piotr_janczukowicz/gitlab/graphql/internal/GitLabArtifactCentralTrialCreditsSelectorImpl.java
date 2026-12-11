package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialCreditsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralTrialCreditsSelectorImpl implements GitLabArtifactCentralTrialCreditsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralTrialCreditsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double remaining() {
        return cursor.scalar("remaining", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double total() {
        return cursor.scalar("total", LeafType.FLOAT);
    }
}
