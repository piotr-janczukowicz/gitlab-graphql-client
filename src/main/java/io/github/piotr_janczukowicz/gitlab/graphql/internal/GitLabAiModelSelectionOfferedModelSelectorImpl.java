package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionOfferedModelSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabAiModelSelectionOfferedModelSelectorImpl implements GitLabAiModelSelectionOfferedModelSelector {

    private final Cursor cursor;

    GitLabAiModelSelectionOfferedModelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String costIndicator() {
        return cursor.scalar("costIndicator", LeafType.STRING);
    }

    @Override
    public List<String> effortLevels() {
        return cursor.scalarList("effortLevels", LeafType.STRING);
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
