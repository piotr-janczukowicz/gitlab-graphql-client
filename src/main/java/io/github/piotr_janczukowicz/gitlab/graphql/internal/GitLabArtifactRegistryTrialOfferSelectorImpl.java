package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryTrialOfferSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryTrialOfferSelectorImpl implements GitLabArtifactRegistryTrialOfferSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryTrialOfferSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer durationDays() {
        return cursor.scalar("durationDays", LeafType.INT);
    }

    @Override
    public @Nullable Double initialCredits() {
        return cursor.scalar("initialCredits", LeafType.FLOAT);
    }
}
