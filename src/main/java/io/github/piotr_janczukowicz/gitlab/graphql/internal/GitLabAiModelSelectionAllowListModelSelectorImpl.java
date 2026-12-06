package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionAllowListModelSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelSelectionAllowListModelSelectorImpl implements GitLabAiModelSelectionAllowListModelSelector {

    private final Cursor cursor;

    GitLabAiModelSelectionAllowListModelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowed() {
        return cursor.requiredScalar("allowed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String costIndicator() {
        return cursor.scalar("costIndicator", LeafType.STRING);
    }

    @Override
    public boolean currentlyChosenModelForFeature() {
        return cursor.requiredScalar("currentlyChosenModelForFeature", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String modelDescription() {
        return cursor.scalar("modelDescription", LeafType.STRING);
    }

    @Override
    public @Nullable String modelProvider() {
        return cursor.scalar("modelProvider", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String ref() {
        return cursor.requiredScalar("ref", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean requiresPaidCredits() {
        return cursor.scalar("requiresPaidCredits", LeafType.BOOLEAN);
    }
}
