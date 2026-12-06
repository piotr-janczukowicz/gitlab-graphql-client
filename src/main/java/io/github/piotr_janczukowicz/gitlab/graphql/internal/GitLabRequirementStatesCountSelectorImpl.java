package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementStatesCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabRequirementStatesCountSelectorImpl implements GitLabRequirementStatesCountSelector {

    private final Cursor cursor;

    GitLabRequirementStatesCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer archived() {
        return cursor.scalar("archived", LeafType.INT);
    }

    @Override
    public @Nullable Integer opened() {
        return cursor.scalar("opened", LeafType.INT);
    }
}
